package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 设备操作日志
 *
 * @author wxd
 * @date 2021-11-30 16:58
 */
@Data
@Accessors(chain = true)
public class OperationLogEntity {

    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 请求串
     */
    private String traceId;

    private String platform;
    /**
     * 用户信息
     */
    private String pin;

    private List<String> pins;

    private String carId;

    private String imei;

    /**
     * 用户名称
     */
    private String name;

    /**
     * 用户手机号
     */
    private String phone;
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
     * 详情
     */
    private String content;

    private Object result;

}
