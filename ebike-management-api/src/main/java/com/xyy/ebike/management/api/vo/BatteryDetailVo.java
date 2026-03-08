package com.xyy.ebike.management.api.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 电池信息视图对象，用于向前端展示电池的各类状态数据
 * 包含电池基本信息、位置信息、状态参数、温度数据等
 *
 * @author JIA BOYAN
 * @date 2025/8/5
 */
@Data
public class BatteryDetailVo {

    /**
     * 电池记录唯一标识ID，数据库自增主键
     */
    private Long id;

    /**
     * 设备唯一标识符，电池硬件设备的唯一编号
     */
    private String devId;

    /**
     * 最后交互时间戳，记录与电池设备的最近一次通信时间（毫秒级）
     */
    private Long txnNo;

    /**
     * 位置类型，描述电池当前所在位置类别
     */
    private String locationType;

    /**
     * 经度坐标，电池当前位置的经度信息
     */
    private BigDecimal longitude;

    /**
     * 纬度坐标，电池当前位置的纬度信息
     */
    private BigDecimal latitude;

    /**
     * GSM小区信息，移动基站小区识别码
     * 用于辅助定位和网络状态判断
     */
    private String gsmCellInfo;

    /**
     * GSM信号强度，数值范围通常为0-100
     * 数值越高表示信号越好
     */
    private Integer gsmSignalStrength;

    /**
     * 电池状态描述
     */
    private String batteryStatus;

    /**
     * 速度信息，单位：km/h
     */
    private BigDecimal speedInfo;

    /**
     * 行驶里程，单位：km
     */
    private BigDecimal drivingMileage;

    /**
     * 总电压，单位：V
     */
    private BigDecimal totalVoltage;

    /**
     * 总电流，单位：A
     */
    private BigDecimal totalCurrent;

    /**
     * 电池荷电状态，单位：%
     */
    private BigDecimal soc;

    /**
     * 剩余容量，单位：Ah
     */
    private BigDecimal remainingCapacity;

    /**
     * 电池单体电压串数
     */
    private Integer batteryCellVoltageSeriesCount;

    /**
     * 电源温度，单位：℃
     */
    private BigDecimal powerTemperature;

    /**
     * 电芯温度，单位：℃
     */
    private BigDecimal cellTemperature;

    /**
     * 环境温度，单位：℃
     */
    private BigDecimal ambientTemperature;

    /**
     * 电池控制状态
     */
    private String batteryControl;

    /**
     * 充放电循环次数
     */
    private Integer cycleCount;

    /**
     * BMS故障信息
     */
    private String bmsFault;

    /**
     * 租户编码
     */
    private String tenantCode;

    /**
     * 记录创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 记录更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 电池类型
     */
    private Integer batteryType;

    private Boolean isOffline;

    private String memberOf;

    /** 电池与用户的距离，单位：km **/
    private BigDecimal distance;
}