package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:44
 */
@Data
public class TenantCo {

    private Long id;

    private String tenantId;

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

    private LocalDateTime createdAt;

    private String settingJson;

    /**
     * 更新用户PIN
     */
    private String updatedPin;

    /**
     * 最近编辑人
     */
    private String updatedName;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;

    /**
     * 服务区名称
     */
    private String[] serviceName;

    /**
     * 人数
     */
    private Integer memberNum;

}
