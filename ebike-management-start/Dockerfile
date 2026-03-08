# 基础镜像
FROM adoptopenjdk/openjdk11

# author
MAINTAINER ljjun

# 设置时区
ENV TZ=Asia/Shanghai

# Java启动参数
ENV JAVA_OPTS="-Duser.timezone=Asia/Shanghai -Djava.security.egd=file:/dev/./urandom"

# 调试参数
ENV DEBUG_PARAM="-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=n,address=*:11111"

# 复制jar文件到路径
ADD target/ebike-management-start.jar /ebike-management-start.jar

# 容器提供的端口号
EXPOSE 8080
EXPOSE 11111

# 启动Jar包
CMD java $JAVA_OPTS $DEBUG_PARAM -jar /ebike-management-start.jar
