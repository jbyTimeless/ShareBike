package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.TenantIotPlatformApi;
import com.xyy.ebike.management.api.clientobject.TenantIotPlatformCo;
import com.xyy.ebike.management.api.dto.CreateTenantIotPlatformCmd;
import com.xyy.ebike.management.api.query.QueryAllTenantIotPlatformQry;
import com.xyy.ebike.management.api.query.QueryTenantIotPlatformQry;
import com.xyy.ebike.management.app.TenantIotPlatformService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/20 23:58
 */
@RestController
public class TenantIotPlatformController implements TenantIotPlatformApi {

    @Autowired
    private TenantIotPlatformService tenantIotPlatformService;

    @JProfiler
    @Override
    public Result<TenantIotPlatformCo> createTenantIotPlatform(@Validated CreateTenantIotPlatformCmd createTenantIotPlatformCmd) {
        TenantIotPlatformCo tenantIotPlatform = tenantIotPlatformService.createTenantIotPlatform(createTenantIotPlatformCmd);
        return ResultHelper.success(tenantIotPlatform);
    }

    @JProfiler
    @Override
    public Result<TenantIotPlatformCo> queryTenantIotPlatform(@Validated QueryTenantIotPlatformQry query) {
        TenantIotPlatformCo tenantIotPlatform = this.tenantIotPlatformService.queryTenantIotPlatform(query.getIotPlatformAppId());
        return ResultHelper.success(tenantIotPlatform);
    }

    @JProfiler
    @Override
    public Result<List<TenantIotPlatformCo>> queryAllTenantIotPlatform(@Validated QueryAllTenantIotPlatformQry query) {
        List<TenantIotPlatformCo> tenantIotPlatforms = tenantIotPlatformService.queryAllTenantIotPlatform();
        return ResultHelper.success(tenantIotPlatforms);
    }
}
