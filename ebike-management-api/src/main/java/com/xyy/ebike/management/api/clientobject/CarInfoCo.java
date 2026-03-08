package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 车辆明细信息
 *
 * @author wxd
 * @date 2021-11-01 11:09
 */
@Data
public class CarInfoCo {

    private static final long serialVersionUID = 1L;

    /**
     * 车辆ID
     */
    private Long id;

    /**
     * 车辆编号
     */
    private String carId;

    /**
     * 车牌号
     */
    private String carNo;

    /**
     * 品牌
     */
    private String brand;
    /**
     * 品牌
     */
    private String model;

    /**
     * 地区编码
     */
    private String area;

    /**
     * 电压方案ID
     */
    private Long voltagePlanId;
    /**
     * 设备编号
     */
    private String imei;

    /**
     * 绑定时间
     */
    private LocalDateTime bindTime;

    /**
     * 是否有头盔 null 无头盔
     */
    private String helmet;
    /**
     * rfid null 无
     */
    private String rfid;

    /**
     * 是否有脚撑 null 无脚撑
     */
    private String kickstand;
    /**
     * 是否有摄像头 null 无
     */
    private String camera;

    /**
     * 是否有道钉 null 无
     */
    private String beacon;
    /**
     * 是否90度 null 无
     */
    private String direction;

    /**
     * 超载检测 1 鞍座监测，0  无
     */
    private Integer overload;

    /**
     * 服务区ID
     */
    private Long serviceId;

    private String serviceName;

    private Map<String, String> availableParts;

    /**
     * 一键还车
     */
    private String oneClickReturn;

    private Long oldServiceId;

    private String batterySn;

    /**
     * 是否有导航 （有导航即代表有仪表）
     */
    private String navigation;

    /**
     * 活动id
     */
    private Long activityId;

    /**
     * 奖励金额
     */
    private Integer rewardMoney;

    /**
     * 过期时间
     */
    private LocalDateTime expirationTime;
}
