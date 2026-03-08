package com.xyy.ebike.management.domain.gateway;

public interface EntityGateway {

    /**
     * 校验code是否存在
     */
    Boolean checkTenantCodeExists(String tenantCode);
}
