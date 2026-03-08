package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 23:05
 */
@Data
public class CreateTenantIotPlatformCmd extends Command {

    /**
     * IOT平台ID
     */
    @NotEmpty
    private String iotPlatformAppId;

    /**
     * IOT平台秘钥
     */
    @NotEmpty
    private String iotPlatformAppSecret;

    /**
     * 租户ID
     */
    @NotEmpty
    private String tenantId;

}
