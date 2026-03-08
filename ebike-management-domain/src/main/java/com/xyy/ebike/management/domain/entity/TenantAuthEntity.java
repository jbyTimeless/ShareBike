package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:30
 */
@Data
@Accessors(chain = true)
public class TenantAuthEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String tenantSecret;

    private String scope;

    private String authorizedGrantTypes;

    private String webServerRedirectUri;

    private String authorities;

    private Integer accessTokenValidity;

    private Integer refreshTokenValidity;

    private String additionalInformation;

    private Integer autoapprove;

}
