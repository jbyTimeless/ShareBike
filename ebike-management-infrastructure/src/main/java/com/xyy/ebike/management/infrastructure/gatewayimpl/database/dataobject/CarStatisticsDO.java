package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 车辆状况统计表
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_car_statistics")
public class CarStatisticsDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 服务区ID
     */
    private Long serviceId;

    /**
     * 可租用
     */
    private Integer canRent;
    /**
     * 预约
     */
    private Integer booking;
    /**
     * 骑行
     */
    private Integer riding;

    /**
     * 临停
     */
    private Integer parking;

    /**
     * 运维中
     */
    private Integer operation;

    /**
     * 低电量
     */
    private Integer lowBattery;

    /**
     * 1-3h
     */
    private Integer freeTimeOneToThree;

    /**
     * 3-6h
     */
    private Integer freeTimeThreeToSix;

    /**
     * 6-12h
     */
    private Integer freeTimeSixToTwelve;

    /**
     * 12-24h
     */
    private Integer freeTimeHalfOrOneDay;

    /**
     * 24-48h
     */
    private Integer freeTimeOneOrTowDay;

    /**
     * 48h以上
     */
    private Integer freeTimeTowDayMore;

    /**
     * 0%
     */
    private Integer voltageZero;

    /**
     * 0-20%
     */
    private Integer voltageZeroToTwenty;

    /**
     * 20-35%
     */
    private Integer voltageTwentyToThirtyFive;

    /**
     * 35以上%
     */
    private Integer voltageThirtyFiveMore;


}
