package com.xyy.ebike.management.api.dto;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.xyy.dto.Command;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

/**
 * 车辆信息表
 *
 * @author wxd
 * @date 2021-10-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CarInfoCmd extends Command {

    /**
     * 车辆编号
     */
    @Excel(name = "车辆编号")
    private String carId;

    /**
     * 设备编号
     */
    private String imei;

    /**
     * 车牌号
     */
    @Excel(name = "车牌号")
    private String carNo;

    /**
     * 品牌
     */
    @Excel(name = "品牌")
    private String brand;
    /**
     * 品牌
     */
    @Excel(name = "型号")
    private String model;

    /**
     * 地区编码
     */
    @Excel(name = "车牌号")
    private String area;

    /**
     * 是否有头盔
     */
    @Excel(name = "是否有头盔")
    private String helmet;

    /**
     * 数量
     */
    @Max(value = 5000L)
    @Min(value = 1L)
    private int num;

    /**
     * 电压方案ID
     */
    private Long voltagePlanId;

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

    private String batterySn;

    /**
     * 超载检测 1-鞍座监测，0—无
     */
    private Integer overload;
}