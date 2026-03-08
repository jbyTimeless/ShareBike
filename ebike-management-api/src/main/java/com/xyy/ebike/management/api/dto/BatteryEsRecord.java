package com.xyy.ebike.management.api.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class BatteryEsRecord {
    /**
     * 电池荷电状态，单位：%
     */
    private BigDecimal soc;

    /**
     * 最后交互时间戳
     */
    private Long txnNo;

    /**
     * 位置类型
     */
    private String locationType;

    /**
     * 经度
     */
    private BigDecimal longitude;

    /**
     * 纬度
     */
    private BigDecimal latitude;

    /**
     * GSM小区信息
     */
    private String gsmCellInfo;

    /**
     * GSM信号强度
     */
    private Integer gsmSignalStrength;

    /**
     * 电池状态
     */
    private String batteryStatus;

    /**
     * 速度信息
     */
    private BigDecimal speedInfo;

    /**
     * 行驶里程（单位：km）
     */
    private BigDecimal drivingMileage;

    /**
     * 总电压（单位：V）*100
     */
    private BigDecimal totalVoltage;

    /**
     * 总电流（单位：A）*100
     */
    private BigDecimal totalCurrent;

    /**
     * 剩余容量（单位：Ah）
     */
    private BigDecimal remainingCapacity;

    /**
     * 电池电芯电压串数
     */
    private String batteryCellVoltageSeriesCount;

    /**
     * 功率温度值（单位：℃）
     */
    private BigDecimal powerTemperature;

    /**
     * 电芯温度值（单位：℃）
     */
    private BigDecimal cellTemperature;

    /**
     * 环境温度（单位：℃）
     */
    private BigDecimal ambientTemperature;

    /**
     * 均衡标志位
     */
    private Boolean balanceFlag;

    /**
     * 总放电（单位：Ah）
     */
    private BigDecimal totalDischarge;

    /**
     * 总充电（单位：Ah）
     */
    private BigDecimal totalCharge;

    /**
     * 预计放电时间（单位：分钟）
     */
    private Integer estimatedDischargeTime;

    /**
     * 循环次数
     */
    private Integer cycleCount;

    /**
     * 设备重置
     */
    private Boolean deviceReset;

    /**
     * BMS开关C_FET状态
     */
    private Boolean bmsSwitchCFetStatus;

    /**
     * BMS开关D_FET状态
     */
    private Boolean bmsSwitchDFetStatus;

    /**
     * 电池离线
     */
    private Boolean batteryOffline;

    /**
     * DTU故障
     */
    private String dtuFault;

    /**
     * BMS故障
     */
    private String bmsFault;

    /**
     * BMS告警
     */
    private String bmsAlarm;

    /**
     * 距离上次保存的分钟数
     */
    private Long minutesSinceLastSave;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    private String distance;
}
