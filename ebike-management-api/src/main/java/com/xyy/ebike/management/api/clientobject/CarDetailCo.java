package com.xyy.ebike.management.api.clientobject;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 车辆明细信息
 *
 * @author wxd
 * @date 2021-11-01 11:09
 */
@Data
public class CarDetailCo extends BaseCo {

    /**
     * 车辆编号
     */
    @Excel(name = "excel.CarInfo.carId")
    private String carId;

    /**
     * 设备号
     */
    @Excel(name = "excel.CarInfo.imei")
    private String imei;

    /**
     * 绑定时间
     */
    @Excel(name = "excel.CarInfo.bindTime",exportFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime bindTime;

    /**
     * 车牌号
     */
    @Excel(name = "excel.CarInfo.carNo")
    private String carNo;

    /**
     * 品牌
     */
    @Excel(name = "excel.CarInfo.brand")
    private String brand;

    /**
     * 型号
     */
    @Excel(name = "excel.CarInfo.model")
    private String model;

    /**
     * 地区编码
     */
    @Excel(name = "excel.CarInfo.area")
    private String area;

    /**
     * 是否有头盔
     */
    @Excel(name = "excel.CarInfo.helmet")
    private String helmet;

    /**
     * rfid
     */
    @Excel(name = "excel.CarInfo.rfid",replace = {"无_0","有_1"})
    private String rfid;

    /**
     * 是否有脚撑
     */
    @Excel(name = "excel.CarInfo.kickstand",replace = {"无_0","有_1"})
    private String kickstand;
    /**
     * 是否有摄像头
     */
    @Excel(name = "excel.CarInfo.camera",replace = {"无_0","有_1"})
    private String camera;

    /**
     * 是否有道钉
     */
    @Excel(name = "excel.CarInfo.beacon",replace = {"无_0","有_1"})
    private String beacon;
    /**
     * 是否90度
     */
    @Excel(name = "excel.CarInfo.direction",replace = {"无_0","有_1"})
    private String direction;

    /**
     * 电压方案ID
     */
    private Long voltagePlanId;

    /**
     * 电压方案名称
     */
    @Excel(name = "excel.CarInfo.voltagePlanName")
    private String voltagePlanName;

    /**
     * 服务区ID
     */
    private Long serviceId;

    /**
     * 服务区名称
     */
    @Excel(name = "excel.CarInfo.serviceName")
    private String serviceName;

    /**
     * 一键还车
     */
    @Excel(name = "excel.CarInfo.oneClickReturn")
    private String oneClickReturn;

    // 是否有导航 0无 1有
    private String navigation;

    // 是否有故障灯 0无 1有
    private String faultLight;
    
    /**
     * 超载检测 1 鞍座监测，0  无
     */
    @Excel(name = "excel.CarInfo.overload",replace = {"无_0","有_1"})
    private Integer overload;

}
