package com.xyy.ebike.management.api.dto;

import lombok.Data;

/**
 * 地理位置模型类，存储经纬度信息
 */
@Data
public class Location {
    // 纬度
    private Double latitude;
    // 经度
    private Double longitude;
    // 时间戳
    private long timestamp;

    public Location(Double latitude, Double longitude, long timestamp) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.timestamp = timestamp;
    }
}
