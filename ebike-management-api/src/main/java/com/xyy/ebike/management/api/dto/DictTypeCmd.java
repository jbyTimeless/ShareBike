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
 * @date 2021/10/26 15:52
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DictTypeCmd extends Command {

    /**
     * 字典ID
     */
    @NotNull(groups = {UpdateGroup.class, DeleteGroup.class})
    private Long id;
    /**
     * 字典名称
     */
    @NotBlank(groups = {CreateGroup.class})
    private String name;

    /**
     * 字典类型
     */
    @NotBlank(groups = {CreateGroup.class})
    private String type;

    /**
     * 状态（1正常 0停用）
     */
    @NotNull
    private Boolean status;

    /**
     * 备注
     */
    private String remark;
}
