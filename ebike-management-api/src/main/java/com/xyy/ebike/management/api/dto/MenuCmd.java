package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/3 19:38
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MenuCmd extends Command {
    /**
     * 菜单ID
     */
    @NotNull(groups = {UpdateGroup.class, DeleteGroup.class})
    private Long id;

    /**
     * 菜单名称
     */
    @NotBlank(groups = {CreateGroup.class})
    private String name;

    /**
     * 权限标识
     */
    @NotBlank(groups = {CreateGroup.class})
    private String perms;

    /**
     * 菜单类型（1目录 2菜单 3按钮）
     */
    @NotBlank(groups = {CreateGroup.class})
    private String type;

    /**
     * 菜单状态（1启用 0禁用）
     */
    @NotNull(groups = {CreateGroup.class})
    private Boolean status;

    /**
     * 父级菜单
     */
    @NotNull(groups = {CreateGroup.class})
    private Long parentId;

    /**
     * 排序序号
     */
    @NotNull(groups = {CreateGroup.class})
    private Integer sort;
}
