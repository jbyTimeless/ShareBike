package com.xyy.ebike.management.infrastructure.gatewayimpl.mq.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 车辆信息
 *
 * @author wxd
 * @date 2021-11-24 17:12
 */
@Data
@Accessors(chain = true)
public class CarInfoKafkaDto implements Serializable {

    private String imei;

    private String tenantId;
    
    private String carId;

    private Integer type;

    private String traceId;
}
