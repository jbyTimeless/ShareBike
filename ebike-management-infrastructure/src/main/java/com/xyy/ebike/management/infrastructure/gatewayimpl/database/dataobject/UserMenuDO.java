package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 菜单导航
 *
 * @author wxd
 * @date 2021-11-09
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_user_menu")
@Accessors(chain = true)
public class UserMenuDO extends BaseDO {

    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 菜单CODE
     */
    private String perms;

    /**
     * 类型 1 平台端  2 商家端
     */
    private Integer type;

}