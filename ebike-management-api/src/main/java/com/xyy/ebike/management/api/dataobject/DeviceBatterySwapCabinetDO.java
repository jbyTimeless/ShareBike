package com.xyy.ebike.management.api.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 换电柜数据传输对象
 * @author JIA BOYAN
 * @date 2025-7-15 14:02
 */
@Data
@TableName("t_management_device_batteryswapcabinet")
public class DeviceBatterySwapCabinetDO {
    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)  // 主键类型为手动输入（bigint类型通常不自动增长）
    private Long id;

    /**
     * 换电柜设备id
     */
    @TableField("dev_id")
    private String devId;

    /**
     * GSM 信号强度
     */
    @TableField("csq")
    private String csq;

    /**
     * 物联网卡号
     */
    @TableField("iccid")
    private String iccid;

    /**
     * 模组IMEI号
     */
    @TableField("imei")
    private String imei;

    /**
     * 柜子经度
     */
    @TableField("longitude")
    private String longitude;

    /**
     * 柜子纬度
     */
    @TableField("latitude")
    private String latitude;

    /**
     * 换电柜状态
     */
    @TableField("cabStatus")
    private Integer cabStatus;

    /**
     * 换电柜总电压
     */
    @TableField("cabVoltage")
    private Integer cabVoltage;

    /**
     * 换电柜总电流
     */
    @TableField("cabCurrent")
    private Integer cabCurrent;

    /**
     * 换电柜实时功率
     */
    @TableField("cabPower")
    private Integer cabPower;

    /**
     * 柜子总用电量
     */
    @TableField("cabElectricity")
    private Integer cabElectricity;

    /**
     * 柜体是否禁用
     */
    @TableField("cabIsEnable")
    private Integer cabIsEnable;

    /**
     * 仓门数量
     */
    @TableField("cabDoorNum")
    private Integer cabDoorNum;


    /**
     * 可借空仓数量
     */
    @TableField("availableEmptyDoorNum")
    private Integer availableEmptyDoorNum;
    /**
     * 48V可借数量
     */
    @TableField("availableBatNum_48v")
    private Integer availableBatNum48v;

    /**
     * 60V可借数量
     */
    @TableField("availableBatNum_60v")
    private Integer availableBatNum60v;

    /**
     * 72V可借数量
     */
    @TableField("availableBatNum_72v")
    private Integer availableBatNum72v;

    /**
     * 最大充电电流
     */
    @TableField("maxChgCurrent")
    private Integer maxChgCurrent;

    /**
     * 水消防功能支持
     */
    @TableField("isWaterFP")
    private Integer isWaterFP;

    /**
     * 消防启动状态
     */
    @TableField("fireProtecSta")
    private Integer fireProtecSta;

    /**
     * 消防电池电压
     */
    @TableField("fireFightBatVoltage")
    private Integer fireFightBatVoltage;

    /**
     * 消防电池充电电流
     */
    @TableField("fireFightBatCurrent")
    private Integer fireFightBatCurrent;

    /**
     * 消防水泵工作电流
     */
    @TableField("fireFightPumpCurrent")
    private Integer fireFightPumpCurrent;

    /**
     * 烟感状态
     */
    @TableField("smokeSta")
    private Integer smokeSta;

    /**
     * 水位箱水位状态
     */
    @TableField("waterSta")
    private Integer waterSta;

    /**
     * 整柜温度
     */
    @TableField("cabTemperature")
    private Integer cabTemperature;

    /**
     * 散热风扇状态
     */
    @TableField("fanSta")
    private Integer fanSta;

    /**
     * LED灯状态
     */
    @TableField("ledSta")
    private Integer ledSta;

    /**
     * 主板软件版本
     */
    @TableField("mainSwVer")
    private String mainSwVer;

    /**
     * 主板硬件版本
     */
    @TableField("mainHwVer")
    private String mainHwVer;

    /**
     * 消防控制板固件版本
     */
    @TableField("upsFwVer")
    private String upsFwVer;

    /**
     * 换电柜温度阈值控制
     */
    @TableField("CabTmpThreshold")
    private Integer cabTmpThreshold;

    /**
     * 换电柜语音音量
     */
    @TableField("CabVolum")
    private Integer cabVolum;

    /**
     * 换电柜重启
     */
    @TableField("CabReboot")
    private Integer cabReboot;

    /**
     * 换电柜满电阈值(可借电量阈值)
     */
    @TableField("SocThreshold")
    private Integer socThreshold;

    /**
     * 机柜二维码字符串
     */
    @TableField("qrCode")
    private String qrCode;

    /**
     * 运行时间
     */
    @TableField("rumTime")
    private Integer rumTime;

    @TableField("tenant_code")
    private String tenantCode;
    /**
     * 站点ID
     */
    @TableField("site_id")
    private Integer siteId;

    @TableField("member_of")
    private String memberOf;

    @TableField("txn_no")
    private String txnNo;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField("create_time")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField("update_time")
    private LocalDateTime updateTime;


    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField("operate_time")
    private LocalDateTime operateTime;
}