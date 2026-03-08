package com.xyy.ebike.management.domain.entity;

import lombok.Data;

import java.util.List;

/**
 * @author wxd
 * @date 2021-11-22 15:23
 */
@Data
public class InterfacePermissionEntity {

    private String roleId;

    private String tenantId;

    private List<MenuEntity> menuList;

    private Long menuId;

    private String menuName;

    private String apis;
}
