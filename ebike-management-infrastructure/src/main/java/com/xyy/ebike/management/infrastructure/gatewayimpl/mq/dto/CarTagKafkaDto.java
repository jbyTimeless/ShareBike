package com.xyy.ebike.management.infrastructure.gatewayimpl.mq.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * @author liu'jia'qing
 * @description
 * @date 2022/6/6 16:16
 */
@Data
@Accessors(chain = true)
public class CarTagKafkaDto implements Serializable {

    private String tenantId;

    private String traceId;

    private Long serviceId;

    private List<CarTagItem> carTagItems;
}
