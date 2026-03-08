package com.xyy.ebike.management.api.clientobject;



import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/11 9:16
 */
@Data
@Accessors(chain = true)
public class CarRestBatteryCO {

    /**
     * 设备号
     */
    private String imei;

    /**
     * 车辆id
     */
    private String carId;

    /**
     * 剩余电量，百分比
     */
    private Integer restBattery;

    /**
     * 电压方案id
     */
    private Long voltagePlanId;

    /**
     * 剩余里程
     */
    private Integer restItinerary;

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
}
