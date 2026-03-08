package com.xyy.ebike.management.api.excel;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BatterySwapCabinetExportVo {

    @Excel(name = "序号", width = 10)
    private Long index;
    @Excel(name = "主板编号", width = 25)
    private String mainBoardNo;

    @Excel(name = "机柜编号", width = 25)
    private String cabinetNo;

    @Excel(name = "可借48V电池数", width = 15)
    private Integer availableBatNum48v;

    @Excel(name = "可借60V电池数", width = 15)
    private Integer availableBatNum60v;

    @Excel(name = "可借72V电池数", width = 15)
    private Integer availableBatNum72v;

    @Excel(name = "设备电压(V)", width = 15)
    private Integer cabVoltage;

    @Excel(name = "设备电流(A)", width = 15)
    private Integer cabCurrent;

    @Excel(name = "机柜温度(℃)", width = 15)
    private Integer cabTemperature;

    @Excel(name = "信号质量", width = 15)
    private String csq;

    @Excel(name = "ICCID", width = 25)
    private String iccid;

    @Excel(name = "IMEI", width = 25)
    private String imei;

    @Excel(name = "经度", width = 15)
    private String longitude;

    @Excel(name = "纬度", width = 15)
    private String latitude;

    @Excel(name = "机柜功率(W)", width = 15)
    private Integer cabPower;

    @Excel(name = "机柜电量(kWh)", width = 15)
    private Integer cabElectricity;

    @Excel(name = "启用状态", width = 15, replace = {"已启用_1", "已禁用_0"})
    private Integer cabIsEnable;

    @Excel(name = "总门数", width = 15)
    private Integer cabDoorNum;

    @Excel(name = "空门数量", width = 15)
    private Integer availableEmptyDoorNum;

    @Excel(name = "最大充电电流(A)", width = 15)
    private Integer maxChgCurrent;

    @Excel(name = "消防电池电压(mV)", width = 15)
    private Integer fireFightBatVoltage;

    @Excel(name = "消防电池电流(mA)", width = 15)
    private Integer fireFightBatCurrent;

    @Excel(name = "消防水泵电流(mA)", width = 15)
    private Integer fireFightPumpCurrent;

    @Excel(name = "水消防功能支持", width = 15, replace = {"支持_1", "不支持_0"})
    private Integer isWaterFP;

    @Excel(name = "消防启动状态", width = 15, replace = {"已启动_1", "未启动_0"})
    private Integer fireProtecSta;

    @Excel(name = "烟雾状态", width = 15, replace = {"异常_1", "正常_0"})
    private Integer smokeSta;

    @Excel(name = "水位状态", width = 15, replace = {"正常_1", "缺水_0"})
    private Integer waterSta;

    @Excel(name = "风扇状态", width = 15, replace = {"运转中_1", "已停止_0"})
    private Integer fanSta;

    @Excel(name = "LED状态", width = 15, replace = {"点亮_1", "熄灭_0"})
    private Integer ledSta;

    @Excel(name = "主控软件版本", width = 15)
    private String mainSwVer;

    @Excel(name = "主控硬件版本", width = 15)
    private String mainHwVer;

    @Excel(name = "UPS固件版本", width = 15)
    private String upsFwVer;

    @Excel(name = "温度阈值(℃)", width = 15)
    private Integer cabTmpThreshold;

    @Excel(name = "机柜容量", width = 15)
    private Integer cabVolum;

    @Excel(name = "SOC阈值(%)", width = 15)
    private Integer socThreshold;

    @Excel(name = "运行时间(s)", width = 15)
    private Integer rumTime;

    @Excel(name = "交易号", width = 20)
    private String txnNo;

    @Excel(name = "机柜重启次数", width = 15)
    private Integer cabReboot;

    @Excel(name = "创建时间", format = "yyyy-MM-dd HH:mm", width = 25)
    private LocalDateTime createTime;

    @Excel(name = "末次更新时间", format = "yyyy-MM-dd HH:mm", width = 25)
    private LocalDateTime updateTime;
}