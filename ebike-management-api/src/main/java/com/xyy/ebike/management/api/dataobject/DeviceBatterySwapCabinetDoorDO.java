package com.xyy.ebike.management.api.dataobject;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("t_management_device_batteryswapcabinet_door")
public class DeviceBatterySwapCabinetDoorDO {


    /**
     * 主键ID
     */
//    @TableId(value = "id", type = IdType.AUTO)
//    private Integer id;

    /**
     * 设备ID
     */
    @TableId(value = "dev_id")
    private String devId;

    @TableField(value = "door_id")
    private Integer doorId;

    /**
     * 交易流水号
     */
    @TableField("txn_no")
    private String txnNo;

    /**
     * 柜门状态
     */
    @TableField("doorSta")
    private Integer doorSta;

    /**
     * 柜体电池状态
     */
    @TableField("batChgSta")
    private Integer batChgSta;

    /**
     * 柜内电池SN
     */
    @TableField("batSn")
    private String batSn;

    /**
     * 电池电压
     */
    @TableField("batVoltage")
    private Integer batVoltage;

    /**
     * 电池实时电流
     */
    @TableField("batCurrent")
    private Integer batCurrent;

    /**
     * SOC
     */
    @TableField("batSoc")
    private Integer batSoc;

    /**
     * SOH
     */
    @TableField("batSoh")
    private Integer batSoh;

    /**
     * 单芯电压串数
     */
    @TableField("batSerialNum")
    private Integer batSerialNum;

    /**
     * XX单芯电压值
     */
    //TODO 处理电芯值
    @TableField("batSingleVoltage")
    private String batSingleVoltage;

    /**
     * 仓体温度值
     */
    @TableField("doorTemperature")
    private Integer doorTemperature;

    /**
     * BMS功率管温度值
     */
    @TableField("batMosTemp")
    private Integer batMosTemp;

    /**
     * 电芯温度值
     */
    @TableField("batTemp")
    private Integer batTemp;

    /**
     * 环境温度
     */
    @TableField("batPackTemp")
    private Integer batPackTemp;

    /**
     * 电池充电时长
     */
    @TableField("batChgDuration")
    private Integer batChgDuration;

    /**
     * 柜门是否禁用
     */
    @TableField("doorEnable")
    private Integer doorEnable;

    /**
     * 电池故障
     */
    @TableField("batError")
    private Integer batError;

    /**
     * 电池告警
     */
    @TableField("batAlarm")
    private Integer batAlarm;

    /**
     * 换电柜充电器状态
     */
    @TableField("chargerSta")
    private Integer chargerSta;

    /**
     * 换电柜柜门故障
     */
    @TableField("doorError")
    private Integer doorError;

    /**
     * 加热状态
     */
    @TableField("ptcSta")
    private Integer ptcSta;

    /**
     * 电池请求充电电压
     */
    @TableField("batRequestVoltage")
    private Integer batRequestVoltage;

    /**
     * 固件版本
     */
    @TableField("unitFwVer")
    private String unitFwVer;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

}
