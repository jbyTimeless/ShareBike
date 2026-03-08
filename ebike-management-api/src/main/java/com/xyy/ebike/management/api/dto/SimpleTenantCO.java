package com.xyy.ebike.management.api.dto;

import lombok.Data;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2022/8/17 17:13
 */
@Data
public class SimpleTenantCO {

    private String tenantId;
    private String tenantName;
    private String alias;
    private String password;
}
