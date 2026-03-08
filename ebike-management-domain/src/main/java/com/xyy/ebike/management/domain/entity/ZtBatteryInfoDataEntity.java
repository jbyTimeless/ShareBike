package com.xyy.ebike.management.domain.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/8/31 9:22
 */
@Data
@Accessors(chain = true)
@ToString
public class ZtBatteryInfoDataEntity {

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
    @JsonProperty(value = "loc_time")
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
    @JsonProperty(value = "bat_time")
    private String batTime;

}
