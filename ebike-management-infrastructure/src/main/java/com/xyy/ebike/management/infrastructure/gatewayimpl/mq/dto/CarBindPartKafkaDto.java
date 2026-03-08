package com.xyy.ebike.management.infrastructure.gatewayimpl.mq.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/10/13 15:55
 */
@Data
@Accessors(chain = true)
public class CarBindPartKafkaDto implements Serializable {

    private String carId;

    private String imei;

    private Integer izBindHelmet;

    private String traceId;

    private String tenantId;

}
