package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.jpush.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Map;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/29 19:59
 */
@Data
public class PushDto {

    /**
     * 租户名称
     */
    @NotBlank
    private String tenantId;
    /**
     * 目标用户
     */
    @NotBlank
    private String userId;

    /**
     * 应用类型 1用户端  2商家端
     */
    @NotNull
    private Integer appType;

    /**
     * 标题
     */
    @NotBlank
    private String title;

    /**
     * 推送内容
     */
    @NotBlank
    private String content;

    /**
     * 附加字段
     */
    private Map<String, String> extraObj;
}
