package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.InterfacePermissionEntity;

import java.util.List;
import java.util.Set;

/**
 * 权限服务
 *
 * @author wxd
 * @date 2021-11-08 13:45
 */
public interface PermissionGateway {

    Set<String> getMenuPermission(Long userId);

    Set<String> getRolePermission(Long userId);

    Long[] getRoleIds(Long userId);

    List<InterfacePermissionEntity> list();
}
