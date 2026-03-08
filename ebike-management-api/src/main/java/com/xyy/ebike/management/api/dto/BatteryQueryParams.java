package com.xyy.ebike.management.api.dto;

import com.xyy.dto.PageQuery;
import lombok.Data;

@Data
public class BatteryQueryParams extends PageQuery {
    /**
     * 最小电池电量
     */
    private Integer minBatteryLevel;

    /**
     * 最大电池电量
     */
    private Integer maxBatteryLevel;


    private Integer offSet;

    private Integer batteryStatus;



    // 其他查询参数...
}