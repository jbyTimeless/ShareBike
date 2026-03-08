package com.xyy.ebike.management.infrastructure.gatewayimpl;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.constant.MsgCodeEnum;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.fence.api.ServiceAreaApi;
import com.xyy.ebike.fence.api.dto.packing.IdsCmd;
import com.xyy.ebike.fence.api.dto.packing.ServiceAreaCO;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.gateway.*;
import com.xyy.ebike.management.domain.query.RoleDomainPageQuery;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.*;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.*;
import com.xyy.exception.BizException;
import com.xyy.fastid.core.FastId;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import com.xyy.ebike.management.domain.entity.RoleEntity;
import com.xyy.ebike.management.domain.entity.RoleManagementEntity;
import com.xyy.ebike.management.domain.entity.TenantEntity;
import com.xyy.ebike.management.domain.entity.UserEntity;
import com.xyy.ebike.management.domain.gateway.*;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.*;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName RoleGatewayImpl.java
 * @Description
 * @createTime 2021年11月02日 16:27:00
 */
@Service
public class RoleGatewayImpl implements RoleGateway {

    @Resource
    private RoleMapper roleMapper;

    @Resource
    private MenuRoleMapper menuRoleMapper;

    @Resource
    private ServiceRoleMapper serviceRoleMapper;

    @Resource
    private HomePageRoleMapper homePageRoleMapper;
    @Resource
    private MenuMapper menuMapper;

    @Resource
    private UserGateway userGateway;

    @Resource
    private ServiceAreaApi serviceAreaApi;

    @Resource
    private MenuRoleGateway menuRoleGateway;

    @Resource
    private ServiceRoleGateway serviceRoleGateway;

    @Resource
    private LoginDeviceGateway loginDeviceGateway;

    @Resource
    private CarInfoRoleRecordMapper carInfoRoleRecordMapper;

    @Resource
    private CarInfoRoleGateway carInfoRoleGateway;

    @Resource
    private UserMapper userMapper;

    @Resource
    private TenantGateway tenantGateway;

    private String ROOT_ROLE_NAME = "admin";

    @Resource
    private FastId fastId;


    @Override
    @Transactional
    @OptLog(businessType = OperationTypeEnum.ROLE_ADD)
    public Long create(RoleEntity entity) {
        RoleDO roleDO = ConvertorHelper.copyProperties(entity, RoleDO.class);
        if (StringUtils.isNotEmpty(entity.getSubTenantId())) {
            roleDO.setTenantId(entity.getSubTenantId());
        }
        // 判断角色name和角色key是否唯一
        checkRoleUnique(roleDO);
        roleDO.setId(fastId.nextId());
        roleDO.setCreatedPin(CommandContextHolder.getPin());
        roleDO.setUpdatedPin(CommandContextHolder.getPin());
        roleDO.setCreatedAt(LocalDateTime.now());
        roleDO.setUpdatedAt(LocalDateTime.now());
        roleDO.setSort(roleDO.getSort() == null ? 0 : roleDO.getSort());
        roleMapper.insertRole(roleDO);
        // 关联菜单
        if (StringUtils.isNotNull(entity.getMenuIds())) {
            menuRoleGateway.batchSave(roleDO.getId(), entity.getMenuIds());
        }
        // 关联服务区
        if (StringUtils.isNotNull(entity.getServiceIds())) {
            serviceRoleGateway.batchSave(roleDO.getId(), entity.getServiceIds());
        }
        return roleDO.getId();
    }


    @Override
    @Transactional
    @OptLog(businessType = OperationTypeEnum.ROLE_UPDATE)
    public Boolean update(RoleEntity entity) {
        RoleDO roleDO = ConvertorHelper.copyProperties(entity, RoleDO.class);
        if (StringUtils.isNotEmpty(entity.getSubTenantId())) {
            roleDO.setTenantId(entity.getSubTenantId());
        }
        checkRoleUnique(roleDO);
        roleMapper.updateById(roleDO);
        if (StringUtils.isNotEmpty(entity.getSubTenantId())) {
            // 获取角色下的人员，更改对应的租户
            List<UserEntity> userByRoleId = userGateway.getUserByRoleId(roleDO.getId());
            List<Long> userIds = userByRoleId.stream().map(m -> m.getId()).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(userIds)) {
                userGateway.updateTenantId(userIds, entity.getSubTenantId());
            }
        }
        // 关联菜单
        menuRoleMapper.delete(new LambdaQueryWrapper<MenuRoleDO>().eq(MenuRoleDO::getRoleId, roleDO.getId()));
        if (StringUtils.isNotEmpty(entity.getMenuIds())) {
            menuRoleGateway.batchSave(roleDO.getId(), entity.getMenuIds());
        }
        // 关联服务区
        serviceRoleMapper.delete(new LambdaQueryWrapper<ServiceRoleDO>().eq(ServiceRoleDO::getRoleId, roleDO.getId()));
        if (StringUtils.isNotEmpty(entity.getServiceIds())) {
            serviceRoleGateway.batchSave(roleDO.getId(), entity.getServiceIds());
        }
        if (entity.getType() != null && entity.getType() == 0) {
            carInfoRoleGateway.delete(entity.getId());
        }
        loginDeviceGateway.cleanByRoleId(entity.getId());
        return true;
    }


    @Override
    @OptLog(businessType = OperationTypeEnum.ROLE_DELETE)
    @Transactional(rollbackFor = Exception.class)
    public Integer delete(Long id) {
        RoleDO roleDO = roleMapper.selectById(id);
        if (roleDO == null) {
            return 0;
        }
        if (roleDO.getStatus()) {
            throw new BizException(MsgCodeEnum.EXCEPTION, "请先禁用再删除");
        }
        // 删除关联用户
        List<UserEntity> userList = userGateway.listByRoleIds(Arrays.asList(id));
        if (StringUtils.isNotEmpty(userList)) {
            // 角色成员不为空,不能删除
            throw new BizException(MsgCodeEnum.EXCEPTION, "必须删除角色内成员,才能删除该角色");
        }
        // 删除服务区关联表
        serviceRoleMapper.delete(new LambdaQueryWrapper<ServiceRoleDO>().eq(ServiceRoleDO::getRoleId, id));
        // 删除菜单关联表
        menuRoleMapper.delete(new LambdaQueryWrapper<MenuRoleDO>().eq(MenuRoleDO::getRoleId, id));
        return roleMapper.deleteById(id);
    }

    @Override
    @OptLog(businessType = OperationTypeEnum.ROLE_PAGE)
    public PageDTO<RoleEntity> getPageList(RoleDomainPageQuery query) {
        LambdaQueryWrapper<RoleDO> queryWrapper = new LambdaQueryWrapper();
        queryWrapper.eq(StringUtils.isNotNull(query.getStatus()), RoleDO::getStatus, query.getStatus());
        queryWrapper.eq(StringUtils.isNotEmpty(query.getName()), RoleDO::getName, query.getName());
        queryWrapper.eq(StringUtils.isNotEmpty(query.getSubTenantId()), RoleDO::getTenantId, query.getSubTenantId());
        // 没有分部ID时，总部用户 需要排除隐藏的租户
        if (StringUtils.isEmpty(query.getSubTenantId())) {
            if (!userGateway.isSuperRoot(CommandContextHolder.getPin())) {
                List<TenantEntity> entityList = tenantGateway.selectHideShare();
                if (!CollectionUtils.isEmpty(entityList)) {
                    List<String> tenantList = entityList.stream().map(TenantEntity::getTenantId).collect(Collectors.toList());
                    queryWrapper.notIn(RoleDO::getTenantId, tenantList);
                }
            }
        }
        PageDTO<RoleEntity> pages = ConvertorHelper.convert(roleMapper.selectPage(new Page<>(query.getPageNum(), query.getPageSize()), queryWrapper), RoleEntity.class);
        if (StringUtils.isNotEmpty(pages.getList())) {
            Map<String, String> tenantMap = tenantGateway.selectTenant();
            pages.getList().forEach(role -> {
                try {
                    role.setTenantName(tenantMap.get(role.getTenantId()));
                } catch (Exception e) {
                    // 角色关联的租户不存在，数据问题
                }
            });
        }
        return pages;
    }

    @Override
    public RoleEntity select(Long id) {
        RoleEntity roleEntity = ConvertorHelper.copyProperties(roleMapper.selectById(id), RoleEntity.class);
        if (roleEntity != null) {
            CarInfoRoleRecordDO record = carInfoRoleRecordMapper.selectOne(new LambdaQueryWrapper<CarInfoRoleRecordDO>().eq(CarInfoRoleRecordDO::getRoleId, id));
            if (record != null) {
                roleEntity.setType(1);
                HashSet<String> roleIds = new HashSet<>();
                roleIds.add(id + "");
                roleEntity.setCarCount(carInfoRoleGateway.list(roleIds).size());
                roleEntity.setRecordTime(record.getCreatedAt());
                UserDO user = userMapper.selectOne(new LambdaQueryWrapper<UserDO>().eq(UserDO::getPin, record.getCreatedPin()));
                roleEntity.setRecordName(user == null ? "已注销" : user.getName());
            } else {
                roleEntity.setType(0);
            }
        }
        return roleEntity;
    }

    @Override
    public List<RoleEntity> list(RoleEntity entity) {
        LambdaQueryWrapper<RoleDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StringUtils.isNotNull(entity.getStatus()), RoleDO::getStatus, entity.getStatus());
        wrapper.like(StringUtils.isNotBlank(entity.getName()), RoleDO::getName, entity.getName());
        wrapper.eq(StringUtils.isNotBlank(entity.getSubTenantId()), RoleDO::getTenantId, entity.getSubTenantId());
        if (StringUtils.isEmpty(entity.getSubTenantId())) {
            // 总部用户 需要排除隐藏的租户
            if (!userGateway.isSuperRoot(CommandContextHolder.getPin())) {
                List<TenantEntity> entityList = tenantGateway.selectHideShare();
                if (!CollectionUtils.isEmpty(entityList)) {
                    List<String> tenantList = entityList.stream().map(TenantEntity::getTenantId).collect(Collectors.toList());
                    wrapper.notIn(RoleDO::getTenantId, tenantList);
                }
            }
        }
        return ConvertorHelper.convert(roleMapper.selectList(wrapper), RoleEntity.class);
    }

    @Override
    public Integer batchUpdate(List<Long> ids, Integer type) {
        if (CollectionUtils.isEmpty(ids)) {
            return 0;
        }
        // admin角色不可操作
        RoleEntity rootRole = this.getRootRole();
        ids.remove(rootRole.getId());
        // 1 启用   2 禁用  3 删除
        if (Objects.equals(type, 1)) {
            roleMapper.update(new RoleDO(), new LambdaUpdateWrapper<RoleDO>().in(RoleDO::getId, ids).set(RoleDO::getStatus, 1).last(" limit " + ids.size()));
        } else if (Objects.equals(type, 2)) {
            roleMapper.update(new RoleDO(), new LambdaUpdateWrapper<RoleDO>().in(RoleDO::getId, ids).set(RoleDO::getStatus, 0).last(" limit " + ids.size()));
            // 清除登录态
            if (ids.isEmpty()) {
                return 0;
            }
            ids.forEach(id -> {
                loginDeviceGateway.cleanByRoleId(id);
            });
        } else if (Objects.equals(type, 3)) {
            batchDeleteRole(ids);
        } else {
            throw new BizException(ManagementMsgCode.PARAM_ERROR);
        }
        return 1;
    }

    private void batchDeleteRole(List<Long> ids) {
        if (ids.isEmpty()) {
            return;
        }
        ids.forEach(id -> {
            this.delete(id);
        });
    }


    @Override
    public Boolean disableEnabled(Long id) {
        RoleDO roleDO = roleMapper.selectById(id);
        if (Objects.isNull(roleDO)) {
            throw new BizException(ManagementMsgCode.ROLE_NOT_EXISTS);
        }
        roleDO.setStatus(!roleDO.getStatus());
        int count = roleMapper.updateById(roleDO);
        loginDeviceGateway.cleanByRoleId(id);
        return count > 0;
    }


    @Override
    public List<RoleEntity> appList(RoleEntity entity) {
        List<RoleEntity> result = new ArrayList<>();
        List<RoleEntity> list = this.list(entity);
        if (CollectionUtil.isEmpty(list)) {
            return result;
        }
        List<Long> roleIds = list.stream().map(RoleEntity::getId).collect(Collectors.toList());
        List<HomePageRoleDO> homePageRoleDOList = homePageRoleMapper.selectList(new LambdaQueryWrapper<HomePageRoleDO>().in(HomePageRoleDO::getRoleId, roleIds));
        Map<Long, List<String>> tabNumMap = null;
        if (CollectionUtil.isNotEmpty(homePageRoleDOList)) {
            tabNumMap = homePageRoleDOList.stream().collect(Collectors.toMap(HomePageRoleDO::getRoleId, HomePageRoleDO::getList, (oldV, newV) -> newV));
        }
        List<ServiceRoleDO> serviceRoleDOList = serviceRoleMapper.selectList(new LambdaQueryWrapper<ServiceRoleDO>().in(ServiceRoleDO::getRoleId, roleIds));
        Map<Long, List<Long>> serviceMap = null;
        if (CollectionUtil.isNotEmpty(serviceRoleDOList)) {
            serviceMap = serviceRoleDOList.stream().collect(Collectors.groupingBy(ServiceRoleDO::getRoleId, Collectors.mapping(ServiceRoleDO::getServiceId, Collectors.toList())));
        }
        List<MenuRoleDO> menuRoleDOList = menuRoleMapper.selectList(new LambdaQueryWrapper<MenuRoleDO>().in(MenuRoleDO::getRoleId, roleIds));
        Map<Long, List<Long>> menuMap = null;
        if (CollectionUtil.isNotEmpty(menuRoleDOList)) {
            menuMap = menuRoleDOList.stream().collect(Collectors.groupingBy(MenuRoleDO::getRoleId, Collectors.mapping(MenuRoleDO::getMenuId, Collectors.toList())));
        }
        for (RoleEntity roleEntity : list) {
            if (tabNumMap != null) {
                List<String> tabCodeList = tabNumMap.get(roleEntity.getId());
                roleEntity.setTabNum(CollectionUtil.isNotEmpty(tabCodeList) ? tabCodeList.size() : 0);
                roleEntity.setTabCodeList(tabCodeList);
            }
            if (serviceMap != null) {
                List<Long> serviceIds = serviceMap.get(roleEntity.getId());
                if (CollectionUtil.isNotEmpty(serviceIds)) {
                    IdsCmd idsCmd = CommandContextHolder.genParam(IdsCmd.class);
                    idsCmd.setIds(serviceIds);
                    List<ServiceAreaCO> serviceList = ResultHelper.getResultData(serviceAreaApi.getServiceAreaByIds(idsCmd));
                    String serviceName = serviceList.stream().map(ServiceAreaCO::getName).collect(Collectors.joining(","));
                    roleEntity.setServiceName(serviceName);
                }
            }
            if (menuMap != null) {
                List<Long> menuIds = menuMap.get(roleEntity.getId());
                if (CollectionUtil.isNotEmpty(menuIds)) {
                    List<MenuDO> menuDOList = menuMapper.selectList(new LambdaQueryWrapper<MenuDO>().in(MenuDO::getId, menuIds));
                    List<String> perms = menuDOList.stream().map(MenuDO::getPerms).collect(Collectors.toList());
                    roleEntity.setPerms(perms);
                }
            }
            result.add(roleEntity);
        }
        return result;
    }

    @Override
    public List<RoleManagementEntity> management(RoleEntity entity) {
        List<RoleManagementEntity> result = new ArrayList<>();
        return result;
    }

    public void checkRoleUnique(RoleDO roleDO) {
        Long roleId = StringUtils.isNull(roleDO.getId()) ? -1L : roleDO.getId();
        if (roleMapper.selectCount(new LambdaQueryWrapper<RoleDO>().eq(RoleDO::getName, roleDO.getName()).eq(RoleDO::getTenantId, roleDO.getTenantId())) > 1) {
            // 有2条一样的，说明迁移已经存在多个了
            throw new BizException(ManagementMsgCode.ROLE_NAME_NOT_UNIQUE);
        }
        RoleDO role = roleMapper.selectOne(new LambdaQueryWrapper<RoleDO>().eq(RoleDO::getName, roleDO.getName()).eq(RoleDO::getTenantId, roleDO.getTenantId()));

        if (StringUtils.isNotNull(role) && role.getId().longValue() != roleId.longValue()) {
            // name不唯一
            throw new BizException(ManagementMsgCode.ROLE_NAME_NOT_UNIQUE);
        }
        role = roleMapper.selectOne(new LambdaQueryWrapper<RoleDO>().eq(RoleDO::getRole, roleDO.getRole()).eq(RoleDO::getTenantId, roleDO.getTenantId()));
        if (StringUtils.isNotNull(role) && role.getId().longValue() != roleId.longValue()) {
            // key 不唯一
            throw new BizException(ManagementMsgCode.ROLE_KEY_NOT_UNIQUE);
        }
    }


    @Override
    public Set<String> selectRoleNameByUserId(Long id) {
        UserEntity userEntity = userGateway.getUserById(id);
        if (userEntity != null) {
            return roleMapper.selectList(
                    new LambdaQueryWrapper<RoleDO>().eq(RoleDO::getId, userEntity.getRoleId())).stream().map(RoleDO::getName).collect(Collectors.toSet()
            );
        }
        return new HashSet<>();
    }

    @Override
    public RoleEntity getRootRole() {
        return getByName(ROOT_ROLE_NAME);
    }

    public RoleEntity getByName(String name) {
        LambdaQueryWrapper<RoleDO> wrapper = new LambdaQueryWrapper<RoleDO>().eq(RoleDO::getName, name).last("limit 1");
        return ConvertorHelper.copyProperties(roleMapper.selectOne(wrapper), RoleEntity.class);
    }
}
