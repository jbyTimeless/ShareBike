package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author wxd
 * @date 2021-11-22 11:38
 */
@Data
public class MoveCarDataCo {

    /**
     * 主键
     */
    private Long id;

    /**
     * 角色ID
     */
    @NotNull
    private Long roleId;

    /**
     * 数据类型(1:换电视图；2:挪车视图)
     */
    @NotNull
    private Integer type;

    /**
     * 起始车辆编号
     */
    @NotNull
    private Integer carIdStart;

    /**
     * 结束车辆编号
     */
    @NotNull
    private Integer carIdEnd;

    /**
     * 剩余电量百分比(%)
     */
    private Integer restBattery;
    /**
     * 电压方案
     */
    private Long[] voltagePlanIds;
}
