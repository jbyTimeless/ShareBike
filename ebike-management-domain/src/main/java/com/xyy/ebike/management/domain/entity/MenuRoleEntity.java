package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 菜单角色关联表
 *
 * @author wxd
 * @date 2021-11-09
 */
@Data
@Accessors(chain = true)
public class MenuRoleEntity {

    private Long id;
    /**
     * 菜单ID
     */
    private Long menuId;

    /**
     * 角色ID
     */
    private Long roleId;

}