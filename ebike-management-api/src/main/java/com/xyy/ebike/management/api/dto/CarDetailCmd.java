package com.xyy.ebike.management.api.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.xyy.dto.Command;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 车辆详情
 *
 * @author wxd
 * @date 2021-11-01 11:15
 */
@Data
public class CarDetailCmd extends Command {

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
     * 型号
     */
    private String model;

    /**
     * 地区编码
     */
    private String area;

    /**
     * 是否有头盔 0 否 1 是
     */
    private String helmet;

    /**
     * 是否有头盔 0无 1有
     */
    private String izHelmet;

    /**
     *超载检测 1 鞍座监测，0  无
     */
    private Integer overload;

    /**
     * 绑定开始时间
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    /**
     * 绑定结束时间
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    /**
     * 电压方案ID
     */
    private Long voltagePlanId;

    /**
     * 服务区ID
     */
    private Long serviceId;

    private String[] imeis;

    /**
     * rfid 0无 1有
     */
    private String rfid;

    /**
     * 是否有脚撑 0无 1有
     */
    private String kickstand;

    /**
     * 是否有摄像头 0无 1有
     */
    private String camera;

    /**
     * 是否有道钉 0无 1有
     */
    private String beacon;
    /**
     * 是否90度 0无 1有
     */
    private String direction;
    /**
     * 一键还车
     */
    private String oneClickReturn;

    // 是否有导航 0无 1有
    private String navigation;

    // 是否有故障灯 0无 1有
    private String faultLight;
}
