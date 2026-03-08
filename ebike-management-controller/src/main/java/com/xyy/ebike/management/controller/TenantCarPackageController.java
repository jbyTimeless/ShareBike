package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.TenantCarPackageApi;
import com.xyy.ebike.management.api.clientobject.TenantCarPackageCo;
import com.xyy.ebike.management.api.dto.TenantCarPackageCmd;
import com.xyy.ebike.management.app.TenantCarPackageService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 租户车辆套餐
 *
 * @author wxd
 * @date 2022-01-10 10:56
 */
@RestController
public class TenantCarPackageController implements TenantCarPackageApi {

    @Resource
    private TenantCarPackageService tenantCarPackageService;

    @JProfiler
    @Override
    public Result<Boolean> add(TenantCarPackageCmd cmd) {
        return ResultHelper.success(tenantCarPackageService.add(cmd));
    }

    @JProfiler
    @Override
    public Result<TenantCarPackageCo> details(TenantCarPackageCmd cmd) {
        return ResultHelper.success(tenantCarPackageService.details(cmd));
    }
}
