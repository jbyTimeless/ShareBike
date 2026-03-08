package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import lombok.experimental.Accessors;

/**
 * 菜单角色关联表
 *
 * @author wxd
 * @date 2021-11-09
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_menu_role")
@Accessors(chain = true)
public class MenuRoleDO extends BaseDO {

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