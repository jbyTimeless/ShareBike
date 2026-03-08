package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/1/4 15:38
 */
@Data
public class CarPackageCmd extends Command {

    /**
     * 车辆套餐ID
     */
    @NotNull(groups = {UpdateGroup.class, QueryGroup.class, DeleteGroup.class})
    private Long id;

    /**
     * 套餐名称
     */
    @NotBlank(groups = {UpdateGroup.class, CreateGroup.class})
    private String name;

    /**
     * 车辆数量
     */
    @NotNull(groups = {UpdateGroup.class, CreateGroup.class})
    private Integer carNumber;

}
