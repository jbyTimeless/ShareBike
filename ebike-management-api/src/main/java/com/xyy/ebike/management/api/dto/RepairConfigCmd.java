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
 * @date 2021/10/28 14:17
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class RepairConfigCmd extends Command {

    /**
     * 报修配置ID
     */
    @NotNull(groups = {UpdateGroup.class, DeleteGroup.class})
    private Long id;

    /**
     * 故障内容
     */
    @NotBlank(groups = {UpdateGroup.class, CreateGroup.class})
    private String content;

//    @NotNull(groups = {CreateGroup.class})
    private String carModel;
}
