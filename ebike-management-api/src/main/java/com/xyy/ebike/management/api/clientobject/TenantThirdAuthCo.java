package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:59
 */
@Data
public class TenantThirdAuthCo {

    private String tenantId;

    private String appId;

    private String appSecret;

    private Integer thirdType;

    private LocalDateTime createdAt;
}
