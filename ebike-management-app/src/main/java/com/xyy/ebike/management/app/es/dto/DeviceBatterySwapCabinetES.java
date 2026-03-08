package com.xyy.ebike.management.app.es.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.dromara.easyes.annotation.IndexField;
import org.dromara.easyes.annotation.IndexId;
import org.dromara.easyes.annotation.IndexName;
import org.dromara.easyes.annotation.rely.FieldType;
import org.dromara.easyes.annotation.rely.IdType;

import java.time.LocalDateTime;

@Data
@IndexName(value = "t_management_device_batteryswapcabinet")
public class DeviceBatterySwapCabinetES {

    @IndexId(type = IdType.UUID)
    private String id;

    /**
     * 换电柜设备id
     */
    @IndexField(fieldType = FieldType.KEYWORD)
    private String devId;

    /**
     * GSM 信号强度
     */
    @IndexField(fieldType = FieldType.KEYWORD)
    private String csq;

    /**
     * 物联网卡号
     */
    @IndexField(fieldType = FieldType.KEYWORD)
    private String iccid;

    /**
     * 模组IMEI号
     */
    @IndexField(fieldType = FieldType.KEYWORD)
    private String imei;

    /**
     * 柜子经度
     */
    @IndexField(fieldType = FieldType.KEYWORD)
    private String longitude;

    /**
     * 柜子纬度
     */
    @IndexField(fieldType = FieldType.KEYWORD)
    private String latitude;

    /**
     * 换电柜状态
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer cabStatus;

    /**
     * 换电柜总电压
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer cabVoltage;

    /**
     * 换电柜总电流
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer cabCurrent;

    /**
     * 换电柜实时功率
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer cabPower;

    /**
     * 柜子总用电量
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer cabElectricity;

    /**
     * 柜体是否禁用
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer cabIsEnable;

    /**
     * 仓门数量
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer cabDoorNum;

    /**
     * 可用仓门数量
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer availableEmptyDoorNum;
    /**
     * 48V可借数量
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer availableBatNum48v;

    /**
     * 60V可借数量
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer availableBatNum60v;

    /**
     * 72V可借数量
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer availableBatNum72v;

    /**
     * 最大充电电流
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer maxChgCurrent;

    /**
     * 水消防功能支持
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer isWaterFP;

    /**
     * 消防启动状态
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer fireProtecSta;

    /**
     * 消防电池电压
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer fireFightBatVoltage;

    /**
     * 消防电池充电电流
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer fireFightBatCurrent;

    /**
     * 消防水泵工作电流
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer fireFightPumpCurrent;

    /**
     * 烟感状态
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer smokeSta;

    /**
     * 水位箱水位状态
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer waterSta;

    /**
     * 整柜温度
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer cabTemperature;

    /**
     * 散热风扇状态
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer fanSta;

    /**
     * LED灯状态
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer ledSta;

    /**
     * 主板软件版本
     */
    @IndexField(fieldType = FieldType.KEYWORD)
    private String mainSwVer;

    /**
     * 主板硬件版本
     */
    @IndexField(fieldType = FieldType.KEYWORD)
    private String mainHwVer;

    /**
     * 消防控制板固件版本
     */
    @IndexField(fieldType = FieldType.KEYWORD)
    private String upsFwVer;

    /**
     * 换电柜温度阈值控制
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer cabTmpThreshold;

    /**
     * 换电柜语音音量
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer cabVolum;

    /**
     * 换电柜重启
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer cabReboot;

    /**
     * 换电柜满电阈值(可借电量阈值)
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer socThreshold;

    /**
     * 机柜二维码字符串
     */
    @IndexField(fieldType = FieldType.KEYWORD)
    private String qrCode;

    /**
     * 运行时间
     */
    @IndexField(fieldType = FieldType.INTEGER)
    private Integer rumTime;

    /**
     * 交易编号
     */
    @IndexField(fieldType = FieldType.KEYWORD)
    private String txnNo;

    /**
     * 创建时间
     */
    @IndexField(
            fieldType = FieldType.DATE,
            dateFormat = "yyyy-MM-dd'T'HH:mm:ss"
    )
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @IndexField(
            fieldType = FieldType.DATE,
            dateFormat = "yyyy-MM-dd'T'HH:mm:ss"
    )
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}