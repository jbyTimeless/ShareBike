package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.InterfacePermissionEntity;
import com.xyy.ebike.management.domain.entity.MenuEntity;
import com.xyy.ebike.management.domain.query.MenuDomainQuery;

import java.util.Collection;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/4 9:52
 */
public interface MenuGateway {

    /**
     * 创建菜单
     * @param entity
     * @return
     */
    Integer create(MenuEntity entity);

    /**
     * 更新菜单
     * @param entity
     * @return
     */
    Integer update(MenuEntity entity);

    /**
     * 删除菜单
     * @param id
     * @return
     */
    Integer delete(Long id);

    /**
     * 获取所有菜单
     * @param query 查询参数
     * @return
     */
    List<MenuEntity> getAllMenu(MenuDomainQuery query);

    List<MenuEntity> getMenuTreeByRoleId(Long roleId);

    List<MenuEntity> getMenuTreeByRoleIds(Long[] roleId);

    List<MenuEntity> list(MenuEntity entity);

    List<MenuEntity> getListByPerms(List<String> perms);

    Collection<String> selectMenuPermsByUserId(Long userId);

    List<InterfacePermissionEntity> selectInterfacePermission();
}
