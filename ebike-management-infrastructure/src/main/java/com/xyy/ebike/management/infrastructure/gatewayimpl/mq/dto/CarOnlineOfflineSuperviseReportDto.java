package com.xyy.ebike.management.infrastructure.gatewayimpl.mq.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/8/12 13:49
 */
@Data
@Accessors(chain = true)
public class CarOnlineOfflineSuperviseReportDto extends Command {

    /**
     * 设备号
     */
    private String imei;

    /**
     * 车辆编号
     */
    private String vehicleCode;

    /**
     * 车架号
     */
    private String vehicleFrame;

    /**
     * 车牌号
     */
    private String vehiclePlate;

    /**
     * 车辆蓝牙设备名称
     */
    private String bluetoothName;

    /**
     * 车辆蓝牙mac
     */
    private String bluetoothMac;

    /**
     * 车辆类型 1单车 2 电单车 3助力车。
     */
    private Integer vehicleType;

    /**
     * 上报时间
     */
    private Long reportTime = System.currentTimeMillis();

    /**
     * 服务区id
     */
    private Long serviceId;

    /**
     * 上报类型
     */
    private String reportType;

}
