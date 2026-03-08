package com.xyy.ebike.management.api.dto;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.xyy.dto.Command;


import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.Max;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 车辆信息表
 *
 * @author wxd
 * @date 2021-10-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CarInfoExcelUpdateCmd extends Command {

    /**
     * 车辆编号
     */
    @Excel(name = "车辆编号")
    @NotBlank
    private String carId;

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
    @Excel(name = "地区编码")
    private String area;

    /**
     * 头盔
     */
    @Excel(name = "头盔")
    private String helmet;

    /**
     * 道钉
     */
    @Excel(name = "道钉")
    private String beacon;

    /**
     * RFID null 无/编号
     */
    @Excel(name = "RFID")
    private String rfid;

    /**
     * 90度
     */
    @Excel(name = "90度")
    private String direction;

    /**
     * 摄像头
     */
    @Excel(name = "摄像头")
    private String camera;

    /**
     * 脚撑
     */
    @Excel(name = "脚撑")
    private String kickstand;

    /**
     * 一键还车
     */
    @Excel(name = "一键还车")
    private String oneClickReturn;

}