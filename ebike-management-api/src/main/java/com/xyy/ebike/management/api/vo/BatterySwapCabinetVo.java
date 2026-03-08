package com.xyy.ebike.management.api.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.xyy.ebike.management.api.dataobject.DeviceBatterySwapCabinetDoorDO;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;


/**
 * @author JIA BOYAN
 * @date 2025/8/5
 */
@Data
public class BatterySwapCabinetVo {

    /**
     * 主键
     */
    private Long id;

    /**
     * 换电柜设备id
     */
    private String cabinetNo;

    //主板id
    private String mainBoardNo;


    /**
     * GSM 信号强度
     */
    private String csq;

    /**
     * 物联网卡号
     */
    private String iccid;

    /**
     * 模组IMEI号
     */
    private String imei;

    /**
     * 柜子经度
     */
    private String longitude;

    /**
     * 柜子纬度
     */
    private String latitude;

    /**
     * 换电柜状态
     */
    private Integer cabStatus;

    /**
     * 换电柜总电压
     */
    private Integer cabVoltage;

    /**
     * 换电柜总电流
     */
    private Integer cabCurrent;

    /**
     * 换电柜实时功率
     */
    private Integer cabPower;

    /**
     * 柜子总用电量
     */
    private Integer cabElectricity;

    /**
     * 柜体是否禁用
     */
    private Integer cabIsEnable;

    /**
     * 仓门数量
     */
    private Integer cabDoorNum;


    /**
     * 可借空仓数量
     */
    private Integer availableEmptyDoorNum;
    /**
     * 48V可借数量
     */
    private Integer availableBatNum48v;

    /**
     * 60V可借数量
     */
    private Integer availableBatNum60v;

    /**
     * 72V可借数量
     */
    private Integer availableBatNum72v;

    /**
     * 最大充电电流
     */
    private Integer maxChgCurrent;

    /**
     * 水消防功能支持
     */
    private Integer isWaterFP;

    /**
     * 消防启动状态
     */
    private Integer fireProtecSta;

    /**
     * 消防电池电压
     */
    private Integer fireFightBatVoltage;

    /**
     * 消防电池充电电流
     */
    private Integer fireFightBatCurrent;

    /**
     * 消防水泵工作电流
     */
    private Integer fireFightPumpCurrent;

    /**
     * 烟感状态
     */
    private Integer smokeSta;

    /**
     * 水位箱水位状态
     */
    private Integer waterSta;

    /**
     * 整柜温度
     */
    private Integer cabTemperature;

    /**
     * 散热风扇状态
     */
    private Integer fanSta;

    /**
     * LED灯状态
     */
    private Integer ledSta;

    /**
     * 主板软件版本
     */
    private String mainSwVer;

    /**
     * 主板硬件版本
     */
    private String mainHwVer;

    /**
     * 消防控制板固件版本
     */
    private String upsFwVer;

    /**
     * 换电柜温度阈值控制
     */
    private Integer cabTmpThreshold;

    /**
     * 换电柜语音音量
     */
    private Integer cabVolum;

    /**
     * 换电柜重启
     */
    private Integer cabReboot;

    /**
     * 换电柜满电阈值(可借电量阈值)
     */
    private Integer socThreshold;

    /**
     * 机柜二维码字符串
     */
    private String qrCode;

    /**
     * 运行时间
     */
    private Integer rumTime;

    /**
     * 站点ID
     */
    private Integer siteId;

    private String memberOf;

    /**
     * 租户编码
     */
    private String tenantCode;

    private List<DeviceBatterySwapCabinetDoorDO> doorList;

    /**
     * 创建时间
     */

    private String txnNo;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime operateTime;
}
