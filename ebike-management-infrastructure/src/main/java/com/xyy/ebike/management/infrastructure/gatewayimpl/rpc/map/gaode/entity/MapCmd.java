package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.gaode.entity;


import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;
import java.util.List;

/**
 * Accessors翻译是存取器。通过该注解可以控制getter和setter方法的形式。使用chain属性，setter方法返回当前对象
 * @author miusen
 * @since 2021-11-16
 */
@Data
@Accessors(chain = true)
public class MapCmd implements Serializable {

    /**
     * 设置默认调用高德 map
     */
    private String api = "aMap";
    @NotBlank
    private String traceId;

    @NotBlank
    private String tenantId;

    private String source;

    /**
     * 经度
     */
    private String longitude;
    /**
     * 纬度
     */
    private String latitude;
    /**
     * 批量经纬度
     */
    private List<Location> locations;
    /**
     * 综合地址
     */
    private String address;
    /**
     * 城市
     */
    private String city;
    /**
     * 出发点
     */
    private String origin;
    /**
     * 目标点
     */
    private String destination;
    /**
     * 导航类型  1:步行导航 2:骑行导航
     */
    private Integer type;


};
