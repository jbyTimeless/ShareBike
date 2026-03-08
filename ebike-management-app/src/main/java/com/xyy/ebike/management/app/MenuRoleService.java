package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.MenuRoleCO;
import com.xyy.ebike.management.api.clientobject.MenuRoleCmd;

import java.util.List;

/**
 * @author wxd
 * @date 2021-12-21 09:40
 */
public interface MenuRoleService {

    List<MenuRoleCO> list(MenuRoleCmd cmd);
}
