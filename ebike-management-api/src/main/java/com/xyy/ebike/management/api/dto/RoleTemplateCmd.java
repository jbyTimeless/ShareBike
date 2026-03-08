package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotEmpty;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/2 16:57
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class RoleTemplateCmd extends Command {

    /**
     * 角色ID
     */
    private Long id;

    /**
     * 角色名称
     */
    @NotEmpty
    private String name;

    /**
     * 角色权限字符串
     */
    @NotEmpty
    private String key;

    /**
     * 显示顺序
     */
    @NotEmpty
    private Integer sort;

    /**
     * 角色状态（1正常 0停用）
     */
    @NotEmpty
    private Boolean status;

    /**
     * 备注
     */
    private String remark;
}
