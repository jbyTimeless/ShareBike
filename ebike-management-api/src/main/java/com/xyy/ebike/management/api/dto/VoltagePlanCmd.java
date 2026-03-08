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
 * 电压方案
 *
 * @author wxd
 * @date 2021-10-26 17:35:27
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class VoltagePlanCmd extends Command {

    /**
     * 电压方案ID
     */
    @NotNull(groups = {UpdateGroup.class, DeleteGroup.class, QueryGroup.class})
    private Long id;

    /**
     * 电压方案名称
     */
    @NotBlank(groups = {CreateGroup.class})
    private String name;

    /**
     * 满电里程
     */
    @NotNull(groups = {CreateGroup.class})
    private Integer fullChangeMileage;

    /**
     * 电池型号
     */
    @NotNull(groups = {CreateGroup.class})
    private String batteryType;

    /**
     * 换电成功阈值
     */
    @NotNull(groups = {CreateGroup.class})
    private Integer changeSuccessThreshold;

    /**
     * 运动中低电压百分比
     */
    @NotNull(groups = {CreateGroup.class})
    private Integer moveLowChangePercent;

    /**
     * 静止中低电压百分比
     */
    @NotNull(groups = {CreateGroup.class})
    private Integer staticLowChangePercent;

    /**
     * 健康骑行里程
     */
    private Integer healthyRidingMileage;

}
