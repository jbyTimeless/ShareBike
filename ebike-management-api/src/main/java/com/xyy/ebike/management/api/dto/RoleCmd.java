package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;


import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * <p>
 * 角色表
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class RoleCmd extends Command {

    private static final long serialVersionUID = 1L;

    /**
     * 角色ID
     */
    @NotNull(groups = {DeleteGroup.class, UpdateGroup.class, QueryGroup.class})
    private Long id;

    /**
     * 角色名称
     */
    @NotBlank(groups = {CreateGroup.class, UpdateGroup.class})
    private String name;

    /**
     * 显示顺序
     */
    private Integer sort;

    /**
     * 角色状态（1正常 0停用）
     */
    private Boolean status;

    /**
     * 备注
     */
    private String remark;

    /**
     * 菜单ID
     */
    private Long[] menuIds;


    /**
     * 服务区ID
     */
    private Long[] serviceIds;

    private Integer type;

    @NotBlank(groups = {CreateGroup.class})
    private String subTenantId;

}
