package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.TenantCarPackageEntity;

/**
 * @author wxd
 * @date 2022-01-10 10:59
 */
public interface TenantCarPackageGateway {
    Boolean add(TenantCarPackageEntity entity);

    TenantCarPackageEntity details(String tenantId);
}
