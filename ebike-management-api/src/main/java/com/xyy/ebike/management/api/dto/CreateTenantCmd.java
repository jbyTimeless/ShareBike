package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:43
 */
@Data
public class CreateTenantCmd extends Command {

    /**
     * 公司名称
     */
    @NotEmpty
    private String companyName;

    /**
     * 用户名
     */
    @NotEmpty
    private String username;

    /**
     * 手机号
     */
    @NotEmpty
    private String phone;

    /**
     * 邮箱地址
     */
    private String email;

    /**
     * 域名信息
     */
    @NotEmpty
    private String domain;

    /**
     * 国家
     */
    @NotEmpty
    private String country;

    /**
     * logo
     */
    @NotEmpty
    private String logo;
    /**
     * slogan
     */
    @NotEmpty
    private String slogan;

    @NotEmpty
    private String tenantName;

    @NotEmpty
    private String settingJson;

    @NotEmpty
    private String appId;

    @NotEmpty
    private String appSecret;

    @NotNull
    private Integer thirdType;

    /**
     * 省份
     */
    @NotEmpty
    private String province;

    @NotEmpty
    private String newTenantId;

    @NotEmpty
    private String tenantSecret;

    @NotEmpty
    private String iotPlatformAppId;

    @NotEmpty
    private String iotPlatformAppSecret;

    @NotEmpty
    private String iotPlatformAppKey;

    @NotEmpty
    private String smsSignName;

}
