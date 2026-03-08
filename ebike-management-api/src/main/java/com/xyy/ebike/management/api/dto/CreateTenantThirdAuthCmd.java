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
public class CreateTenantThirdAuthCmd extends Command {

    /**
     * 租户ID
     */
    @NotEmpty
    private String tenantId;

    /**
     * 三方 APP ID
     */
    private String appId;

    /**
     * 三方 APP 秘钥
     */
    private String appSecret;

    /**
     * 三方 类型
     */
    private Integer thirdType;

}
