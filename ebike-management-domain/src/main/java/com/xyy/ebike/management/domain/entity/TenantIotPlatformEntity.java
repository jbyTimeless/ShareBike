package com.xyy.ebike.management.domain.entity;

import lombok.Data;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:30
 */
@Data
public class TenantIotPlatformEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String iotPlatformAppId;

    private String iotPlatformAppSecret;

    private String iotPlatformAppKey;
}
