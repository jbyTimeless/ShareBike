package com.xyy.ebike.management.api.clientobject;

import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

/**
 * 商家端APP换电视图配置
 *
 * @author wxd
 * @date 2021-11-22 10:30
 */
@Data
@Accessors(chain = true)
public class ChangeBatteryConfigCo {

    /**
     * 主键
     */
    private Long id;

    /**
     * 角色ID
     */
    private Long roleId;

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

    /**
     * 是否过滤骑行中车辆:1-是,0-否
     */
    private Boolean izFilteredRiding;

}
