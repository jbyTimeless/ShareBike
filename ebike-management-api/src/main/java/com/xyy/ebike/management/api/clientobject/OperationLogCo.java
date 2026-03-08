package com.xyy.ebike.management.api.clientobject;

import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * @author wxd
 * @date 2021-11-30 11:19
 */
@Data
@Accessors(chain = true)
public class OperationLogCo {

    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 请求串
     */
    private String traceId;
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

    /**
     * 详情
     */
    private String content;

    private Object result;

}
