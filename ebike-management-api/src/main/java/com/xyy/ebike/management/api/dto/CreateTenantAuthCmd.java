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
public class CreateTenantAuthCmd extends Command {

    /**
     * 租户ID
     */
    @NotEmpty
    private String tenantId;

    /**
     * 租户秘钥
     */
    @NotEmpty
    private String tenantSecret;

    /**
     * 权限范围
     */
    private String scope;

    /**
     * 支持的授权的类型
     */
    @NotEmpty
    private String authorizedGrantTypes;

    /**
     * web 重定向URL
     */
    private String webServerRedirectUri;

    /**
     * authorities
     */
    private String authorities;

    /**
     * accessToken 过期时间 （秒）
     */
    @NotEmpty
    private Integer accessTokenValidity;

    /**
     *  refreshToken 过期时间 （秒）
     */
    @NotEmpty
    private Integer refreshTokenValidity;

    /**
     * 附加信息
     */
    private String additionalInformation;

    /**
     * 自动确认
     */
    private Integer autoapprove;
}
