package com.xyy.ebike.management.api.query;


import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;


/**
 * @author JIA BOYAN
 * @date 2025/8/5
 */
@Data
public class BatteryDetailPageQuery {

    private String devId;

    private Integer batteryStatus = 1;

    private Integer pageNum = 1 ;

    private Integer pageSize = 10;

    private String memberOf;

    /**
     * 排序字段
     */
    private List<OrderItem> orders = null;

    private Boolean searchCount = true ;

    /**
     * 是否在线
     * 1 - 查询updateTime < 15min
     * 2 - 查询updateTime >= 15min
     */
    @JsonProperty("isBatteryOnline")
    private String isBatteryOnline;

}
