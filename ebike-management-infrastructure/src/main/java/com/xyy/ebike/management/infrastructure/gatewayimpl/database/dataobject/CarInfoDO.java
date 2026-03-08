package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 车辆信息表
 *
 * @author wxd
 * @date 2021-10-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_car_info")
@Accessors(chain = true)
public class CarInfoDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * 车辆ID
     */
    @TableId(type = IdType.ASSIGN_ID)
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
     * 设备编号
     */
    private String imeiMac;

    /**
     * 绑定时间
     */
    private LocalDateTime bindTime;

    /**
     * 是否有头盔 空字符串 无头盔 ’1‘表示普通头盔,其他字符串表示头盔mac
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
     * 超载检测配件 0无,1鞍座监测
     */
    private Integer overload;

    /**
     * 服务区ID
     */
    private Long serviceId;

    /**
     * 一键还车
     */
    private String oneClickReturn;

    // 导航
    private String navigation;

    // 故障灯
    private String faultLight;

    /**
     * 电池编号（三方）
     */
    private String batterySn;

    /**
     * 是否上架
     */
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
