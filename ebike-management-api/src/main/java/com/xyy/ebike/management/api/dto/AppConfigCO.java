package com.xyy.ebike.management.api.dto;

import lombok.Data;

import java.util.List;

/**
 * @Description
 * @Author HU WEI
 * Date 2022/8/15 22:42
 */
@Data
public class AppConfigCO {

    private String tenantId;

    private String tenantName;

    private String alias;

    private String clientDomain;

    private String businessDomain;

    /**
     * 二维码规则
     */
    private List<String> qrCodes;

    /**
     * 主题
     */
    private AppThemeCO theme;
}
