package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 电压方案实体
 *
 * @author wxd
 * @date 2021-10-26 18:00
 */
@Data
@Accessors(chain = true)
public class VoltagePlanEntity extends BaseEntity{

    /**
     * 电压方案ID
     */
    private Long id;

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


}
