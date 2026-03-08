package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.InterfacePermissionEntity;
import com.xyy.ebike.management.domain.entity.UserEntity;
import com.xyy.ebike.management.domain.gateway.MenuGateway;
import com.xyy.ebike.management.domain.gateway.PermissionGateway;
import com.xyy.ebike.management.domain.gateway.RoleGateway;
import com.xyy.ebike.management.domain.gateway.UserGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 权限服务实现
 *
 * @author wxd
 * @date 2021-11-08 13:49
 */
@Service
public class PermissionGatewayImpl implements PermissionGateway {

    @Resource
    private MenuGateway menuGateway;

    @Resource
    private RoleGateway roleGateway;

    @Resource
    private UserGateway userGateway;

    @Override
    public Set<String> getMenuPermission(Long userId) {
        Set<String> perms = new HashSet<String>();
        perms.addAll(menuGateway.selectMenuPermsByUserId(userId));
        return perms;
    }

    @Override
    public Set<String> getRolePermission(Long userId) {
        Set<String> roles = new HashSet<String>();
        UserEntity userEntity = userGateway.getUserById(userId);
        if (userEntity != null && StringUtils.isNotNull(userEntity.getRoleId())) {
            roles.add(userEntity.getRoleId().toString());
        }
        return roles;
    }

    @JProfiler
    @Override
    public Long[] getRoleIds(Long userId) {
        UserEntity userEntity = userGateway.getUserById(userId);
        return userEntity == null ? new Long[]{} : new Long[]{userEntity.getRoleId()};
    }

    @Override
    public List<InterfacePermissionEntity> list() {
        return menuGateway.selectInterfacePermission();
    }
}
