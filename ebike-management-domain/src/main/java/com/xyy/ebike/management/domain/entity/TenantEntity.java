package com.xyy.ebike.management.domain.entity;

import lombok.Data;


/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:30
 */
@Data
public class TenantEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Integer type;

    private String tenantName;

    /**
     * 别名
     */
    private String alias;

    /**
     * 小程序名称
     */
    private String appletName;

    /**
     * 公司地址
     */
    private String companyAddress;

    private String companyName;

    private String logo;

    private String slogan;

    private String copyright;

    private String icp;

    private String username;

    private String phone;

    private String email;

    private String domain;

    private String country;

    private String province;

    private String settingJson;

    private String newTenantId;

    private String tenantSecret;

    private String iotPlatformAppId;

    private String iotPlatformAppSecret;

    private String iotPlatformAppKey;

    private String appId;

    private String appSecret;

    private Integer thirdType;

    /**
     * 中台 appSecret
     */
    private String multiServerApiSecret;

    /**
     * 中台 appKey
     */
    private String multiServerApiKey;

    private String smsSignName;

    /**
     * 服务区名称
     */
    private String[] serviceName;

}
