package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:59
 */
@Data
public class TenantAuthCo {

    private String tenantId;

    private String tenantSecret;

    private String scope;

    private String authorizedGrantTypes;

    private String webServerRedirectUri;

    private String authorities;

    private Integer accessTokenValidity;

    private Integer refreshTokenValidity;

    private String additionalInformation;

    private Integer autoapprove;

    private LocalDateTime createdAt;
}
