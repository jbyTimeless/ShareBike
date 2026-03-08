#!/bin/bash
# ==============================================================================
# 脚本名称：deploy_ebike_management.sh
# 脚本功能：构建SpringBoot项目、管理镜像备份、部署容器并推送镜像到Harbor
# 适用环境：Linux系统（需安装Docker、Maven、Java）
# 镜像仓库：uu-tools.uuswap.cn:8543/uuswap/java/ebike-management-start
# 备份目录：/home/.jenkins/docker_bk
# 维护人员：李建军
# 编写日期：2025-09-23
# ==============================================================================

# --------------- 全局变量定义 ---------------
IMAGE_BASE="uu-tools.uuswap.cn:8543/uuswap/java/ebike-management-start"
CONTAINER_NAME="ebike-management"
HOST_IP=$(hostname -I | awk '{print $1}')
PORT_MAPPING="-p 8083:8083 -p 10001:10001 -p 20001:20001 -p 9998:9998"
BACKUP_DIR="/home/.jenkins/docker_bk"
BACKUP_LIST="${BACKUP_DIR}/deployment_history.txt"
MAX_BACKUPS=5
HARBOR_REPO="${IMAGE_BASE}"

# 日志输出格式化
log_info() { echo -e "[$(date +'%Y-%m-%d %H:%M:%S')] [INFO] $1"; }
log_warn() { echo -e "[$(date +'%Y-%m-%d %H:%M:%S')] [WARN] $1"; }
log_error() { echo -e "[$(date +'%Y-%m-%d %H:%M:%S')] [ERROR] $1"; exit 1; }


# --------------- 工具函数定义 ---------------
# 安全执行命令并检查结果
safe_exec() {
    local cmd=$1
    local success_msg=$2
    local error_msg=$3
    
    if eval "$cmd"; then
        log_info "$success_msg"
        return 0
    else
        log_error "$error_msg (错误码: $?)"
        return 1
    fi
}

# 检查命令是否存在
command_exists() {
    command -v "$1" >/dev/null 2>&1
}

# 获取容器使用的镜像
get_container_image() {
    local container_name=$1
    docker inspect --format '{{.Config.Image}}' "$container_name" 2>/dev/null
}


# --------------- 环境检查 ---------------
log_info "===== 开始执行ebike-management项目部署脚本 ====="
log_info "【环境检查】验证依赖工具..."

# 检查Java
if ! command_exists java; then
    log_error "Java未安装或未配置环境变量"
else
    JAVA_VERSION=$(java -version 2>&1 | head -1 | awk -F '"' '{print $2}')
    log_info "Java版本：${JAVA_VERSION}"
fi

# 检查Maven
if ! command_exists mvn; then
    log_error "Maven未安装或未配置环境变量"
else
    MAVEN_VERSION=$(mvn -v | head -1 | awk '{print $3}')
    log_info "Maven版本：${MAVEN_VERSION}"
fi

# 检查Docker
if ! command_exists docker; then
    log_error "Docker未安装"
elif ! systemctl is-active --quiet docker; then
    log_error "Docker服务未启动，请执行 'sudo systemctl start docker'"
else
    DOCKER_VERSION=$(docker -v | awk '{print $3}' | sed 's/,//g')
    log_info "Docker版本：${DOCKER_VERSION}"
fi

# 检查主机IP
if [ -z "${HOST_IP}" ]; then
    log_error "无法获取主机IP，请检查网络配置"
else
    log_info "部署主机IP：${HOST_IP}"
fi

# 检查备份目录
if [ ! -d "${BACKUP_DIR}" ]; then
    log_info "创建备份目录：${BACKUP_DIR}"
    safe_exec "mkdir -p ${BACKUP_DIR}" "备份目录创建成功" "无法创建备份目录"
fi

# 检查备份清单文件
if [ ! -f "${BACKUP_LIST}" ]; then
    log_info "创建部署历史清单：${BACKUP_LIST}"
    safe_exec "touch ${BACKUP_LIST}" "部署历史清单创建成功" "无法创建部署历史清单"
fi

log_info "【环境检查】所有依赖工具正常"


# --------------- 执行Maven构建并获取镜像标签 ---------------
log_info "===== 开始Maven构建 ====="
log_info "执行命令：mvn clean package -DskipTests -U"

# 记录构建前的镜像列表（用于后续对比）
PRE_BUILD_IMAGES=$(docker images --format "{{.Repository}}:{{.Tag}}" | grep "${IMAGE_BASE}" || true)

# 执行构建
safe_exec "mvn clean package -DskipTests -U" "Maven构建成功" "Maven构建失败，请检查项目配置"

# 获取构建后新增的镜像标签（增强版逻辑）
log_info "正在识别最新构建的镜像标签..."
POST_BUILD_IMAGES=$(docker images --format "{{.Repository}}:{{.Tag}}" | grep "${IMAGE_BASE}" || true)

# 对比构建前后的镜像列表，找到新增的镜像标签
# 兼容两种情况：新增标签 或 同标签但更新的镜像
NEW_IMAGE=$(comm -13 <(echo "$PRE_BUILD_IMAGES" | sort) <(echo "$POST_BUILD_IMAGES" | sort) | head -n 1)

# 如果没有新增标签（如使用latest标签），通过创建时间判断最新镜像
if [ -z "${NEW_IMAGE}" ]; then
    log_info "未检测到新增标签，尝试通过创建时间识别最新镜像..."
    NEW_IMAGE=$(docker images --format "{{.Repository}}:{{.Tag}} {{.Created}}" "${IMAGE_BASE}" 2>/dev/null | 
                sort -k2 -r | 
                head -n 1 | 
                awk '{print $1}')
fi

if [ -z "${NEW_IMAGE}" ] || ! docker images --format "{{.Repository}}:{{.Tag}}" | grep -q "^${NEW_IMAGE}$"; then
    log_error "未检测到新构建的镜像，请检查Maven Docker插件配置"
fi

# 提取镜像标签
IMAGE_TAG=$(echo "${NEW_IMAGE}" | awk -F: '{print $NF}')
log_info "成功识别最新镜像：${NEW_IMAGE}"
log_info "镜像标签：${IMAGE_TAG}"


# --------------- 备份旧镜像（仅当存在运行中的旧容器时执行） ---------------
log_info "===== 开始处理镜像备份 ====="

# 获取当前运行容器使用的镜像（仅当容器存在时）
RUNNING_IMAGE=""
if docker ps --format "{{.Names}}" | grep -q "^${CONTAINER_NAME}$"; then
    RUNNING_IMAGE=$(get_container_image "${CONTAINER_NAME}")
    log_info "当前运行容器使用的镜像：${RUNNING_IMAGE}"
else
    log_info "未检测到运行中的旧容器，无需备份镜像"
fi

# 仅当存在运行中的旧容器且使用的是目标仓库镜像时才进行备份
if [ -n "${RUNNING_IMAGE}" ] && echo "${RUNNING_IMAGE}" | grep -q "${IMAGE_BASE}"; then
    # 检查该镜像是否已备份
    if ! grep -q "${RUNNING_IMAGE}" "${BACKUP_LIST}"; then
        log_info "备份当前运行的旧镜像：${RUNNING_IMAGE}"
        # 保存镜像到备份目录
        img_tag=$(echo "${RUNNING_IMAGE}" | awk -F: '{print $NF}')
        backup_file="${BACKUP_DIR}/ebike-management-${img_tag}.tar"
        
        if docker save -o "${backup_file}" "${RUNNING_IMAGE}"; then
            log_info "镜像备份成功：${backup_file}"
            # 记录到部署历史
            echo "$(date +'%Y-%m-%d %H:%M:%S') - BACKUP - ${RUNNING_IMAGE}" >> "${BACKUP_LIST}"
        else
            log_warn "镜像备份失败：${RUNNING_IMAGE}，继续执行部署流程"
        fi
    else
        log_info "镜像已备份，跳过：${RUNNING_IMAGE}"
    fi

    # 检查备份数量，超过限制则删除最早的
    backup_count=$(ls -1 "${BACKUP_DIR}/ebike-management-"*.tar 2>/dev/null | wc -l)
    if [ "${backup_count}" -gt "${MAX_BACKUPS}" ]; then
        log_info "备份数量超过${MAX_BACKUPS}个，开始清理最早的备份..."
        # 找到最早的备份文件（按创建时间排序）
        oldest_backup=$(ls -1t "${BACKUP_DIR}/ebike-management-"*.tar 2>/dev/null | tail -1)
        if [ -n "${oldest_backup}" ]; then
            # 从历史记录中删除对应的条目
            oldest_tag=$(basename "${oldest_backup}" | sed 's/ebike-management-\(.*\)\.tar/\1/')
            sed -i "/${oldest_tag}/d" "${BACKUP_LIST}"
            # 删除备份文件
            if rm -f "${oldest_backup}"; then
                log_info "已删除最早的备份：${oldest_backup}"
            else
                log_warn "删除最早的备份失败：${oldest_backup}"
            fi
        fi
    fi
fi

# 限制备份清单文件大小
if [ -f "${BACKUP_LIST}" ] && [ $(stat -c%s "${BACKUP_LIST}") -gt 102400 ]; then  # 100KB = 102400 bytes
    log_info "备份清单文件超过100KB，截断文件保留最新记录"
    # 保留最后100行
    tail -n 100 "${BACKUP_LIST}" > "${BACKUP_LIST}.tmp" && mv "${BACKUP_LIST}.tmp" "${BACKUP_LIST}" || log_warn "截断清单文件失败"
fi


# --------------- 清理旧容器和镜像 ---------------
log_info "===== 开始清理旧资源 ====="

# 停止并删除旧容器（仅当存在时）
if docker ps -a --format "{{.Names}}" | grep -q "^${CONTAINER_NAME}$"; then
    log_info "停止旧容器：${CONTAINER_NAME}"
    if docker stop "${CONTAINER_NAME}"; then
        log_info "旧容器已停止"
        log_info "删除旧容器：${CONTAINER_NAME}"
        if docker rm "${CONTAINER_NAME}"; then
            log_info "旧容器已成功删除"
        else
            log_error "删除旧容器失败，请手动处理"
        fi
    else
        log_error "停止旧容器失败，请手动处理"
    fi
else
    log_info "未发现旧容器 ${CONTAINER_NAME}，跳过容器清理步骤"
fi

# 删除同仓库的旧镜像（已备份的运行镜像）
if [ -n "${RUNNING_IMAGE}" ] && [ "${RUNNING_IMAGE}" != "${NEW_IMAGE}" ]; then
    log_info "开始清理旧镜像：${RUNNING_IMAGE}"
    if docker rmi -f "${RUNNING_IMAGE}"; then
        log_info "旧镜像已成功删除"
    else
        log_warn "删除旧镜像失败（可能被其他容器引用），继续执行部署流程"
    fi
else
    log_info "无需要清理的旧镜像"
fi


# --------------- 启动新容器 ---------------
log_info "===== 启动新容器 ====="
DOCKER_RUN_CMD="docker run --name ${CONTAINER_NAME} --restart=always -d ${PORT_MAPPING} -e HOST_IP=${HOST_IP} ${NEW_IMAGE}"
log_info "执行启动命令：${DOCKER_RUN_CMD}"

if ${DOCKER_RUN_CMD}; then
    # 验证启动状态
    sleep 3
    if docker ps --format "{{.Names}}" | grep -q "^${CONTAINER_NAME}$"; then
        CONTAINER_ID=$(docker ps --filter "name=${CONTAINER_NAME}" --format "{{.ID}}")
        log_info "新容器启动成功！容器ID：${CONTAINER_ID:0:12}"
        log_info "容器日志（前10行）："
        docker logs --tail 10 "${CONTAINER_NAME}"
        # 记录新部署到历史清单
        echo "$(date +'%Y-%m-%d %H:%M:%S') - DEPLOYED - ${NEW_IMAGE}" >> "${BACKUP_LIST}"
    else
        log_error "容器启动后状态异常，请执行 'docker logs ${CONTAINER_NAME}' 查看详情"
    fi
else
    log_error "新容器启动失败"
fi


# --------------- 推送镜像到Harbor仓库 ---------------
log_info "===== 推送镜像到Harbor仓库 ====="

# 推送镜像（依赖已提前登录的状态）
log_info "开始推送镜像：${NEW_IMAGE}"
if docker push "${NEW_IMAGE}"; then
    log_info "镜像推送成功：${NEW_IMAGE}"
    # 记录推送信息到历史清单
    echo "$(date +'%Y-%m-%d %H:%M:%S') - PUSHED - ${NEW_IMAGE}" >> "${BACKUP_LIST}"
else
    log_error "镜像推送失败，请确保已登录Harbor仓库（建议提前执行 'docker login ${HARBOR_REPO%/*}' 进行登录）"
fi


# --------------- 部署完成 ---------------
log_info "===== 部署脚本执行完成 ====="
log_info "部署结果：✅ 成功启动最新版本容器并完成镜像管理"
log_info "验证方式："
log_info "1. 容器状态：docker ps | grep ${CONTAINER_NAME}"
log_info "2. 应用日志：docker logs -f ${CONTAINER_NAME}"
log_info "3. 访问应用：http://${HOST_IP}:8083"
log_info "4. 备份管理：查看 ${BACKUP_DIR} 目录和 ${BACKUP_LIST} 清单"
exit 0
