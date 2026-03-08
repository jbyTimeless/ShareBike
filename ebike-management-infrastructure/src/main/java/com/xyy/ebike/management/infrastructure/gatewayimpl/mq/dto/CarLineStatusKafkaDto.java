package com.xyy.ebike.management.infrastructure.gatewayimpl.mq.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 车辆上下线实体
 *
 * @author wxd
 * @date 2021-11-24 17:12
 */
@Data
@Accessors(chain = true)
public class CarLineStatusKafkaDto implements Serializable {

    private String tenantId;

    private String carId;

    private String imei;

    private Integer type;

    private Long serviceId;

    private String traceId;
}
