package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.clientobject.TenantCarPackageCo;
import com.xyy.ebike.management.api.dto.TenantCarPackageCmd;
import com.xyy.ebike.management.app.TenantCarPackageService;
import com.xyy.ebike.management.domain.entity.TenantCarPackageEntity;
import com.xyy.ebike.management.domain.gateway.TenantCarPackageGateway;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author wxd
 * @date 2022-01-10 10:58
 */
@Service
public class TenantCarPackageServiceImpl implements TenantCarPackageService {

    @Resource
    private TenantCarPackageGateway tenantCarPackageGateway;

    @Override
    public Boolean add(TenantCarPackageCmd cmd) {
        return tenantCarPackageGateway.add(ConvertorHelper.copyProperties(cmd, TenantCarPackageEntity.class));
    }

    @Override
    public TenantCarPackageCo details(TenantCarPackageCmd cmd) {
        return ConvertorHelper.copyProperties(tenantCarPackageGateway.details(cmd.getTenantId()), TenantCarPackageCo.class);
    }
}
