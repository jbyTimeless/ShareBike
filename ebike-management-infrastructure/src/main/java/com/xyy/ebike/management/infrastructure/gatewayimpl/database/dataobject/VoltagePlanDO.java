package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 电压方案
 *
 * @author wxd
 * @date 2021-10-26 17:35:27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_voltage_plan")
public class VoltagePlanDO extends BaseDO {

    private static final long serialVersionUID = 1L;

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
