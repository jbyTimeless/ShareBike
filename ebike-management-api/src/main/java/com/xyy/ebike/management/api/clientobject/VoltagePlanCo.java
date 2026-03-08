package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * 电压方案列表出参
 *
 * @author wxd
 * @date 2021-10-28 09:57
 */
@Data
public class VoltagePlanCo extends BaseCo {

    /**
     * 电压方案ID
     */
    private String id;

    /**
     * 电压方案名称
     */
    private String name;

    /**
     * 满电里程
     */
    private Integer fullChangeMileage;

    /**
     * 电池型号
     */
    private String batteryType;

    /**
     * 换电成功阈值
     */
    private Integer changeSuccessThreshold;

    /**
     * 运动中低电压百分比
     */
    private Integer moveLowChangePercent;

    /**
     * 静止中低电压百分比
     */
    private Integer staticLowChangePercent;

    /**
     * 健康骑行里程
     */
    private Integer healthyRidingMileage;

    public void setId(Long id){
        this.id = String.valueOf(id);
    }
}
