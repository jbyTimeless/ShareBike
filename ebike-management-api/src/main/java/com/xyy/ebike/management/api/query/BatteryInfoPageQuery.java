package com.xyy.ebike.management.api.query;


import lombok.Data;

/**
 * @description: TODO
 * @author JIA BOYAN
 * @date 2025年7月4日
 */
@Data
public class BatteryInfoPageQuery{

    //电池状态
    private String status;

    private String batId;
    //页码
    private Integer pn=1;

    //每页数量
    private Integer ps=5;

    private Object city;

    private String memberOf;
}
