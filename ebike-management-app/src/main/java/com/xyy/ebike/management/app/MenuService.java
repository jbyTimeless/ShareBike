package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.MenuCO;
import com.xyy.ebike.management.api.dto.IdCmd;
import com.xyy.ebike.management.api.dto.MenuCmd;
import com.xyy.ebike.management.api.dto.UserCmd;
import com.xyy.ebike.management.api.query.MenuQuery;

import java.util.List;

/**
 * <p>
 * 菜单表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-03
 */
public interface MenuService {

    /**
     * 创建菜单
     *
     * @param cmd
     * @return
     */
    Integer create(MenuCmd cmd);

    /**
     * 更新菜单
     *
     * @param cmd
     * @return
     */
    Integer update(MenuCmd cmd);

    /**
     * 删除菜单
     *
     * @param id
     * @return
     */
    Integer delete(Long id);

    /**
     * 获取菜单树
     *
     * @param query
     * @return
     */
    List<MenuCO> getMenuTree(MenuQuery query);

    List<MenuCO> getMenuTreeByRoleId(IdCmd cmd);

    List<MenuCO> list(MenuCmd cmd);

    List<MenuCO> getMenu(List<MenuCO> allMenu);

    List<MenuCO> all(MenuCmd cmd);

    List<MenuCO> getMenuByPin(UserCmd cmd);
}
