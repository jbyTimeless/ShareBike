package com.xyy.ebike.management.domain.entity;

import com.xyy.starter.operationlog.annotation.CarId;
import com.xyy.starter.operationlog.annotation.Imei;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 车辆信息
 *
 * @author wxd
 * @date 2021-10-29 11:40
 */
@Data
@Accessors(chain = true)
public class CarInfoEntity extends BaseEntity {

    /**
     * 车辆ID
     */
    private Long id;

    /**
     * 车辆编号
     */
    @CarId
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
     * 电压方案名称
     */
    private String voltagePlanName;
    /**
     * 设备编号
     */
    @Imei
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
     * 是否有头盔 null 无头盔
     */
    private String izHelmet;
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
     * 超载检测配件 0无,1鞍座监测
     */
    private Integer overload;

    /**
     * 绑定开始时间
     */
    private LocalDateTime startTime;

    /**
     * 绑定结束时间
     */
    private LocalDateTime endTime;

    /**
     * 服务区ID
     */
    private Long serviceId;
    /**
     * 服务区名称
     */
    private String serviceName;

    /**
     * 入库日期 yyyyMMdd
     */
    private String createTime;

    private Double lng;

    private Double lat;

    private String[] imeis;

    /**
     * 一键还车
     */
    private String oneClickReturn;

    private String batterySn;

    // 是否有导航 0无 1有
    private String navigation;

    // 是否有故障灯 0无 1有
    private String faultLight;

    private Long oldServiceId;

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
