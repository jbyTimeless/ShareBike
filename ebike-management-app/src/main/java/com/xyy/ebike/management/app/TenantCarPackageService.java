package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.TenantCarPackageCo;
import com.xyy.ebike.management.api.dto.TenantCarPackageCmd;

/**
 * @author wxd
 * @date 2022-01-10 10:58
 */
public interface TenantCarPackageService {

    Boolean add(TenantCarPackageCmd cmd);

    TenantCarPackageCo details(TenantCarPackageCmd cmd);
}
