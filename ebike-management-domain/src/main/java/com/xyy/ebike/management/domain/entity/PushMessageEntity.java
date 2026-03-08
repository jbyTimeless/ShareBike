package com.xyy.ebike.management.domain.entity;

import lombok.Data;

import java.util.Map;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/3 14:38
 */
@Data
public class PushMessageEntity {
    /**
     * 租户名称
     */
    private String tenantId;
    /**
     * 目标用户
     */
    private String userId;

    /**
     * 应用类型 1用户端  2商家端
     */
    private Integer appType;

    /**
     * 标题
     */
    private String title;

    /**
     * 推送内容
     */
    private String content;

    /**
     * 附加字段
     */
    private Map<String, String> extraObj;
}
