package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.dto.UserMenuCmd;

/**
 * 便捷导航
 *
 * @author wxd
 * @date 2022-02-21 10:15
 */
public interface UserMenuService {

    Boolean save(UserMenuCmd cmd);
}
