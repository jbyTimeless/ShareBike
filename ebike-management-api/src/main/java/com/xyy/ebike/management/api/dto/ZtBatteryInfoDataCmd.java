package com.xyy.ebike.management.api.dto;

import lombok.Data;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/8/30 15:35
 */
@Data
public class ZtBatteryInfoDataCmd {

    /**
     * 电池编号
     */
    private String uid;
    /**
     * 电池位置
     */
    private String loc;
    /**
     * 位置采集时间
     */
    private String locTime;
    /**
     * 剩余电量
     */
    private Integer remain;
    /**
     * 是否在线
     */
    private Integer online;
    /**
     * 电压
     */
    private Integer voltage;
    /**
     * 充电开关
     */
    private String charge;
    /**
     * 放电开关
     */
    private String discharge;
    /**
     * 电池数据采集时间
     */
    private String batTime;

}
