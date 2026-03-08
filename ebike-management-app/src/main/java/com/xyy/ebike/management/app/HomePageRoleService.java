package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.HomePageRoleCO;
import com.xyy.ebike.management.api.dto.HomePageRoleCmd;
import com.xyy.ebike.management.api.dto.IdCmd;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName HomePageRoleService.java
 * @Description
 * @createTime 2022年01月13日 18:02:00
 */
public interface HomePageRoleService {
    HomePageRoleCO getByRoleId(IdCmd cmd);

    void addOrUpdate(HomePageRoleCmd cmd);
}
