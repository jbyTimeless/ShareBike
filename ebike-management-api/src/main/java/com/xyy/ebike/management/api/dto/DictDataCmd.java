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
 * @author liu'li'yi
 * @description
 * @date 2021/10/27 11:04
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DictDataCmd extends Command {

    /**
     * 字典数据ID
     */
    @NotNull(groups = {UpdateGroup.class, DeleteGroup.class})
    private Long id;

    /**
     * 字典排序
     */
    @NotNull(groups = {CreateGroup.class})
    private Integer sort;

    /**
     * 字典标签
     */
    @NotBlank(groups = {CreateGroup.class})
    private String label;

    /**
     * 字典键值
     */
    @NotNull(groups = {CreateGroup.class})
    private Integer value;

    /**
     * 字典类型
     */
    @NotBlank(groups = {CreateGroup.class, QueryGroup.class})
    private String type;

    /**
     * 状态（1正常 0停用）
     */
    @NotNull(groups = {CreateGroup.class})
    private Boolean status;

    /**
     * 备注
     */
    private String remark;
}
