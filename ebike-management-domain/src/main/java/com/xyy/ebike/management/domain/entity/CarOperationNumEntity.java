package com.xyy.ebike.management.domain.entity;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/14 10:19
 */
@Data
public class CarOperationNumEntity extends BaseEntity {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 服务区ID
     */
    private Long serviceId;

    /**
     * 车辆数
     */
    private Integer count;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private List<Long> serviceIds;
}
