package com.xyy.ebike.management.api.clientobject;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/3 19:50
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MenuCO extends BaseCo {
    /**
     * 菜单ID
     */
    private Long id;

    /**
     * 菜单名称
     */
    private String name;

    /**
     * 菜单类型
     */
    private String type;

    /**
     * 菜单状态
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

    /**
     * 子菜单
     */
    private List<MenuCO> children;
}
