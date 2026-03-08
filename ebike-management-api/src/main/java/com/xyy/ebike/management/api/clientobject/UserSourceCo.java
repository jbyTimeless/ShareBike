package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

import java.util.List;

/**
 * 用户角色入参
 *
 * @author wxd
 * @date 2021-12-21 15:15
 */
@Data
public class UserSourceCo {

    private List<MenuCO> saasMenuList;

    private Long[] saasMenuIds;

    private List<MenuCO> toolMenuList;

    private Long[] toolMenuIds;

    private Long[] serviceList;

    private Long[] serviceIds;
}
