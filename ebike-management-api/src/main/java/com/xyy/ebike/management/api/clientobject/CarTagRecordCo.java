package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/5/23 17:27
 */
@Data
public class CarTagRecordCo {

    private Long id;

    private Long serviceId;

    /**
     * 车辆编号
     */
    private String carId;

    /**
     * 是否存在任务
     */
    private Boolean izHaveTask;

    private String typeName;

    private Boolean typeIzDel;


    private String opName;

    private String opPhone;

    /**
     * 是否取消
     */
    private Boolean izCancel;

    /**
     * 取消标签人
     */
    private String cancelName;

    /**
     * 取消标签时间
     */
    private LocalDateTime cancelAt;

    private String cancelPin;

    private LocalDateTime createdAt;

    private String createdPin;
}
