package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;


import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 车辆绑定设备
 *
 * @author wxd
 * @date 2021-10-29 17:25
 */
@Data
public class CarBindDeviceCmd extends Command {

    /**
     * 车辆编号
     */
    private String carId;

    /**
     * 设备编号
     */
    private String imei;

    /**
     * 头盔 MAC 地址
     */
    private String helmet;

    private Double lng;

    private Double lat;

}
