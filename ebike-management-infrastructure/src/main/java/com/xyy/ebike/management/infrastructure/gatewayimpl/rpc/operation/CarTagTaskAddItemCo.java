package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.operation;

import lombok.Data;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/7/1 10:48
 */
@Data
public class CarTagTaskAddItemCo {

    private String carId;

    private Long alarmTaskId;

    private Long fixTaskId;

    /**
     * 挪车任务id
     */
    private Long moveTaskId;

    private Integer typeId;
}
