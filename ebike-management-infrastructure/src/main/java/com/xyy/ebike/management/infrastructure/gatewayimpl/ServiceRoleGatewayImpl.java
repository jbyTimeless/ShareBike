package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ResultHelper;
import com.xyy.ebike.fence.api.ServiceAreaApi;
import com.xyy.ebike.fence.api.dto.packing.BaseCmd;
import com.xyy.ebike.fence.api.dto.packing.ServiceAreaIDCO;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.UserEntity;
import com.xyy.ebike.management.domain.gateway.ServiceRoleGateway;
import com.xyy.ebike.management.domain.gateway.UserGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.RoleDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.ServiceRoleDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.RoleMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.ServiceRoleMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author wxd
 * @date 2021-12-01 14:40
 */
@Service
public class ServiceRoleGatewayImpl extends ServiceImpl<ServiceRoleMapper, ServiceRoleDO> implements ServiceRoleGateway {

    @Resource
    private ServiceRoleMapper serviceRoleMapper;

    @Resource
    private ServiceAreaApi serviceAreaApi;

    @Resource
    private UserGateway userGateway;

    @Resource
    private RoleMapper roleMapper;

    @Override
    public Long[] getServiceIdsByRole(Set<String> roles) {
        LambdaQueryWrapper<ServiceRoleDO> wrapper = new LambdaQueryWrapper<ServiceRoleDO>().in(ServiceRoleDO::getRoleId, roles);
        List<ServiceRoleDO> list = serviceRoleMapper.selectList(wrapper);
        return list.stream().map(ServiceRoleDO::getServiceId).toArray(Long[]::new);
    }

    @Override
    public Long[] getServiceIdsByRole(Long[] roles) {
        LambdaQueryWrapper<ServiceRoleDO> wrapper = new LambdaQueryWrapper<ServiceRoleDO>().in(ServiceRoleDO::getRoleId, roles);
        List<ServiceRoleDO> list = serviceRoleMapper.selectList(wrapper);
        return list.stream().map(ServiceRoleDO::getServiceId).toArray(Long[]::new);
    }

    @Override
    public Long[] getAllService() {
        List<ServiceAreaIDCO> serviceList = ResultHelper.getResultData(serviceAreaApi.getAllService(CommandContextHolder.genParam(BaseCmd.class)));
        if (StringUtils.isNotEmpty(serviceList)) {
            return serviceList.stream().map(ServiceAreaIDCO::getId).toArray(Long[]::new);
        }
        return null;
    }

    @Override
    public Long[] getRoleByServiceId(Long serviceId) {
        return serviceRoleMapper.selectList(new LambdaQueryWrapper<ServiceRoleDO>()
                .in(ServiceRoleDO::getServiceId, serviceId)).stream().map(ServiceRoleDO::getRoleId).toArray(Long[]::new);
    }

    @Override
    public Long[] getUserByServiceId(Long serviceId) {
        // 获取服务区对应的角色
        List<Long> roleIds = serviceRoleMapper.selectList(new LambdaQueryWrapper<ServiceRoleDO>()
                .eq(ServiceRoleDO::getServiceId, serviceId)).stream().map(ServiceRoleDO::getRoleId).collect(Collectors.toList());
        if (StringUtils.isEmpty(roleIds)) {
            return null;
        }
        return userGateway.listByRoleIds(roleIds).stream().map(UserEntity::getId).toArray(Long[]::new);
    }

    @Override
    public Long[] getUserByServiceIds(List<Long> serviceIds) {
        // 获取服务区对应的角色
        Set<Long> roleIdSet = serviceRoleMapper.selectList(new LambdaQueryWrapper<ServiceRoleDO>()
                        .in(ServiceRoleDO::getServiceId, serviceIds))
                .stream().map(ServiceRoleDO::getRoleId).collect(Collectors.toSet());
        if (StringUtils.isEmpty(roleIdSet)) {
            return null;
        }
        // 过滤禁用的角色
        List<Long> roleIds = roleMapper.selectList(new LambdaQueryWrapper<RoleDO>()
                        .in(RoleDO::getId, roleIdSet)
                        .eq(RoleDO::getStatus, 1)
                        .select(RoleDO::getId))
                .stream().map(RoleDO::getId).collect(Collectors.toList());
        return userGateway.listByRoleIds(roleIds).stream().map(UserEntity::getId).toArray(Long[]::new);
    }

    @Override
    public boolean batchSave(Long roleId, Long[] serviceIds) {
        List<ServiceRoleDO> list = new ArrayList<>();
        for (int i = 0; i < serviceIds.length; i++) {
            list.add(new ServiceRoleDO().setRoleId(roleId).setServiceId(serviceIds[i]));
        }
        return this.saveBatch(list);
    }
}
