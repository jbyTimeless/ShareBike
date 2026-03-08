package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/8/8 10:35
 */
@Data
public class CarSwitchLockLogCo {

    /**
     * 用户信息
     */
    private String pin;

    private String carId;

    private String imei;
    /**
     * 操作时间
     */
    private LocalDateTime time;
    /**
     * 事件类型
     */
    private String eventType;

    /**
     * 事件名称
     */
    private String eventName;

    /**
     * 用户名称
     */
    private String name;

    /**
     * 用户手机号
     */
    private String phone;

}
