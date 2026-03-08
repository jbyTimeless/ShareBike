package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 菜单表
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-03
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("t_management_menu")
public class MenuDO extends BaseDO2 {

    private static final long serialVersionUID = 1L;

    /**
     * 菜单ID
     */
    private Long id;

    /**
     * 菜单名称
     */
    private String name;

    /**
     * 菜单类型（1目录 2菜单 3按钮）
     */
    private String type;

    /**
     * 菜单状态（1启用 0禁用）
     */
    private Boolean status;

    /**
     * 父级菜单
     */
    private Long parentId;

    /**
     * 权限标识
     */
    private String perms;

    /**
     * 接口映射
     */
    private String apis;

    /**
     * 排序序号
     */
    private Integer sort;

}
