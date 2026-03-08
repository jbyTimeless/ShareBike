package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/5/23 13:52
 */
@Data
public class CarTagTypeCmd extends Command {

    @NotNull(groups = {DeleteGroup.class, UpdateGroup.class})
    private Integer id;

    @NotBlank(groups = {CreateGroup.class,UpdateGroup.class})
    @Size(max = 5,groups = {CreateGroup.class,UpdateGroup.class})
    private String tagName;

    @NotNull(groups = {DeleteGroup.class})
    private Integer typeId;

    private Boolean izEnable;
}
