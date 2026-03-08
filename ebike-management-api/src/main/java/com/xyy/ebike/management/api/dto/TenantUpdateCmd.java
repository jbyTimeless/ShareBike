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
public class TenantUpdateCmd extends Command {

    @NotNull
    private Long id;

    /**
     * 公司名称
     */
    private String companyName;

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

    /**
     * 用户名
     */
    private String username;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 邮箱地址
     */
    private String email;

    /**
     * 域名信息
     */
    private String domain;

    /**
     * 国家
     */
    private String country;

    /**
     * logo
     */
    private String logo;
    /**
     * slogan
     */
    private String slogan;

    private String tenantName;

}
