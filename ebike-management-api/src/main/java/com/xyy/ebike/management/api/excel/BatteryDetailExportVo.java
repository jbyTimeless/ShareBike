package com.xyy.ebike.management.api.excel;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class BatteryDetailExportVo {

    @Excel(name = "序号", width = 10)
    private Long index;

    @Excel(name = "电池编码", width = 30)
    private String devId;

    @Excel(name = "电池型号", width = 12)
    private String batteryTypeStr;

    @Excel(name = "交互时间戳", width = 20)
    private Long txnNo;

    @Excel(name = "位置类型", width = 12)
    private String locationTypeStr;

    @Excel(name = "信号强度(dBm)", width = 12)
    private Integer gsmSignalStrength;

    @Excel(name = "速度(km/h)", width = 12)
    private BigDecimal speedInfo;

    @Excel(name = "总电流(mA)", width = 12)
    private BigDecimal totalCurrent;

    @Excel(name = "剩余容量(mAh)", width = 14)
    private BigDecimal remainingCapacity;

    @Excel(name = "单体电压数", width = 12)
    private Integer batteryCellVoltageSeriesCount;

    @Excel(name = "单体温度(℃)", width = 12)
    private BigDecimal cellTemperature;

    @Excel(name = "环境温度(℃)", width = 12)
    private BigDecimal ambientTemperature;

    @Excel(name = "电池控制", width = 12)
    private String batteryControlStr;

    @Excel(name = "循环次数", width = 10)
    private Integer cycleCount;

    @Excel(name = "电池经度", width = 12)
    private BigDecimal longitude;

    @Excel(name = "电池纬度", width = 12)
    private BigDecimal latitude;

    @Excel(name = "基站小区信息", width = 25)
    private String gsmCellInfo;

    @Excel(name = "电池状态", width = 12)
    private String batteryStatusStr;

    @Excel(name = "当前电量", width = 10)
    private BigDecimal soc;

    @Excel(name = "总电压(mV)", width = 12)
    private BigDecimal totalVoltage;

    @Excel(name = "电池温度(℃)", width = 12)
    private BigDecimal powerTemperature;

    @Excel(name = "行驶里程(m)", width = 12)
    private BigDecimal drivingMileage;

    @Excel(name = "在线状态", width = 10)
    private String offline;

    @Excel(name = "故障代码", width = 15)
    private String bmsFaultStr;

    @Excel(name = "创建时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @Excel(name = "末次更新时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

}

