package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.MenuRoleEntity;

import java.util.List;

/**
 * @author wxd
 * @date 2021-12-21 09:42
 */
public interface MenuRoleGateway {

    List<MenuRoleEntity> list(MenuRoleEntity copyProperties);

    List<MenuRoleEntity> listByMenuIds(List<Long> menuIds);

    boolean batchSave(Long roleId, Long[] menuIds);

}
