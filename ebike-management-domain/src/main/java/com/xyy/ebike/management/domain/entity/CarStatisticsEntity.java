package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/15 9:28
 */
@Data
@Accessors(chain = true)
public class CarStatisticsEntity extends BaseEntity{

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

    private List<Long> serviceIds;
}
