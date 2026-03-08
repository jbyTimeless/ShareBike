package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.TenantIotPlatformEntity;

import java.util.List;

public interface TenantIotPlatformGateway {

    void insert(TenantIotPlatformEntity tenantIotPlatform);

    TenantIotPlatformEntity queryTenantIotPlatform(String iotPlatformAppId);

    List<TenantIotPlatformEntity> selectAllList();
}
