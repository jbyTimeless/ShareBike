package com.xyy.ebike.management.api.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;


/**
 * 设备属性记录表
 *
 * @author JIA BOYAN
 * @date 2025-06-19 12:50
 */
@Data
@TableName("t_management_device_battery_record")
public class DeviceBatteryDO {

    @TableField(value = "dev_id")
    private String devId;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 最后交互时间戳
     */
    @TableField(value = "txn_no")
    private Long txnNo;

    @TableField(value = "location_type")
    private String locationType;

    @TableField(value = "longitude")
    private BigDecimal longitude;

    @TableField(value = "latitude")
    private BigDecimal latitude;

    @TableField(value = "gsm_cell_info")
    private String gsmCellInfo;

    @TableField(value = "gsm_signal_strength")
    private Integer gsmSignalStrength;

    @TableField(value = "battery_status")
    private String batteryStatus;

    @TableField(value = "speed_info")
    private BigDecimal speedInfo;

    @TableField(value = "driving_mileage")
    private BigDecimal drivingMileage;

    @TableField(value = "total_voltage")
    private BigDecimal totalVoltage;

    @TableField(value = "total_current")
    private BigDecimal totalCurrent;

    @TableField(value = "soc")
    private BigDecimal soc;

    @TableField(value = "remaining_capacity")
    private BigDecimal remainingCapacity;

    @TableField(value = "battery_cell_voltage_series_count")
    private Integer batteryCellVoltageSeriesCount;

//    @TableField("battery_cell_voltage_values")
//    private Integer batteryCellVoltageValues;

    @TableField(value = "power_temperature")
    private BigDecimal powerTemperature;

    @TableField(value = "cell_temperature")
    private BigDecimal cellTemperature;

    @TableField(value = "ambient_temperature")
    private BigDecimal ambientTemperature;

    @TableField(value = "battery_control")
    private String batteryControl;

    @TableField(value = "balance_flag")
    private Boolean balanceFlag;


    @TableField(value = "total_discharge")
    private BigDecimal totalDischarge;

    @TableField(value = "total_charge")
    private BigDecimal totalCharge;


    @TableField(value = "estimated_discharge_time")
    private Integer estimatedDischargeTime;



    @TableField(value = "cycle_count")
    private Integer cycleCount;


    @TableField(value = "device_reset")
    private Boolean deviceReset;

    @TableField(value = "motion_report_frequency")
    private Integer motionReportFrequency;

    @TableField(value = "static_report_frequency")
    private Integer staticReportFrequency;

    @TableField(value = "storage_report_frequency")
    private Integer storageReportFrequency;

    @TableField(value = "config_report_service")
    private String configReportService;

    private String cabinetDoorId;

    private String swapCabinetDeviceId;

    @TableField(value = "bms_switch_c_fet_status")
    private Boolean bmsSwitchCFetStatus;

    @TableField(value = "bms_switch_d_fet_status")
    private Boolean bmsSwitchDFetStatus;

    @TableField(value = "bms_switch_setting")
    private String bmsSwitchSetting;

    @TableField(value = "battery_offline")
    private Boolean batteryOffline;

    @TableField(value = "dtu_fault")
    private String dtuFault;

    @TableField(value = "bms_fault")
    private String bmsFault;

    @TableField(value = "bms_alarm")
    private String bmsAlarm;

    @TableField(value = "battery_type")
    private Integer batteryType;

    @TableField(value = "tenant_code")
    private String tenantCode;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time")
    private LocalDateTime updateTime;

    @TableField(value = "member_of")
    private String memberOf;

    /** 电池与用户的距离，单位：km **/
    @TableField(exist = false)
    private BigDecimal distance;
}