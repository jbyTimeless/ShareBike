package com.xyy.ebike.management.api.co;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class LocationCmd {
    /**
     * 电池编号
     */
    private String devId;

    /**
     * 经度
     */
    private BigDecimal longitude;

    /**
     * 纬度
     */
    private BigDecimal latitude;

    /**
     * 查询半径 km
     */
    private BigDecimal radius;

    /**
     * 最低电池电量百分比
     */
    private BigDecimal minSoc;


    /**
     * 电池状态
     */
    private String batteryStatus;
    
    /**
     * 是否在线
     * 1 - 查询updateTime < 15min
     * 2 - 查询updateTime >= 15min
     */
    @JsonProperty("isBatteryOnline")
    private String isBatteryOnline;

    private LocalDateTime threshold;
}
