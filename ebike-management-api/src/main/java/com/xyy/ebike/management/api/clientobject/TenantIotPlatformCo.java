package com.xyy.ebike.management.api.clientobject;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/20 23:52
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TenantIotPlatformCo {

    /**
     * IOT平台 appId
     */
    private String iotPlatformAppId;


    /**
     * IOT平台 appSecret
     */
    private String iotPlatformAppSecret;


    private String iotPlatformAppKey;

    /**
     * 租户ID
     */
    private String tenantId;
}
