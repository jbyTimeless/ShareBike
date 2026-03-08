package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/21 11:09
 */
@Data
@Accessors(chain = true)
public class GoogleMapCmd extends Command {

    private Long id;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 纬度
     */
    private String dimension;

    /**
     * 地址构成
     */
    private String addressComponents;

    /**
     * 地址
     */
    private String formattedAddress;

    /**
     * geometry
     */
    private String geometry;

    /**
     * 地址id
     */
    private String placeId;

    /**
     * v
     */
    private String types;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    public GoogleMapCmd() {
    }

    public GoogleMapCmd(String longitude, String dimension, String formattedAddress) {
        this.longitude = longitude;
        this.dimension = dimension;
        this.formattedAddress = formattedAddress;
    }
}