package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2023/04/27 14:00
 */
@Data
public class TenantCountDO {
    private String tenantId;

    private Integer count;
}
