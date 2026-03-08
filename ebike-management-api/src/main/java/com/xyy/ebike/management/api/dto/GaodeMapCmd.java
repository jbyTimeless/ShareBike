package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/22 15:58
 */
@Data
@Accessors(chain = true)
public class GaodeMapCmd extends Command {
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
     * 综合地址
     */
    private String address;

    /**
     * 国家
     */
    private String country;

    /**
     * 省
     */
    private String province;

    /**
     * 城市编码
     */
    private String cityCode;

    /**
     * 城市
     */
    private String city;

    /**
     * 行政区编码
     */
    private String adCode;

    /**
     * 所在区
     */
    private String district;

    /**
     * 乡镇街道编码
     */
    private String townCode;

    /**
     * 乡镇/街道
     */
    private String township;

    /**
     * 海域
     */
    private String seaArea;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    public GaodeMapCmd() {
    }

    public GaodeMapCmd(String longitude, String dimension, String address) {
        this.longitude = longitude;
        this.dimension = dimension;
        this.address = address;
    }
}
