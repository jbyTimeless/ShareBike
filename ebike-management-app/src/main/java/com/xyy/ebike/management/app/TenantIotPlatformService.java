package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.TenantIotPlatformCo;
import com.xyy.ebike.management.api.dto.CreateTenantIotPlatformCmd;

import java.util.List;

public interface TenantIotPlatformService {

    TenantIotPlatformCo createTenantIotPlatform(CreateTenantIotPlatformCmd createTenantIotPlatformCmd);

    TenantIotPlatformCo queryTenantIotPlatform(String iotPlatformAppId);

    List<TenantIotPlatformCo> queryAllTenantIotPlatform();
}
