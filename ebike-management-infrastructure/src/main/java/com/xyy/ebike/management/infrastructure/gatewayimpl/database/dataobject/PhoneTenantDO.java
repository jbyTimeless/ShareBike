package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import lombok.Data;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2022/8/17 16:55
 */
@Data
public class PhoneTenantDO {

    private String tenantId;
    private String tenantName;
    private String alias;
    private String password;
}
