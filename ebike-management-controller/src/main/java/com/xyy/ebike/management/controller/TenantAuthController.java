package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.TenantAuthApi;
import com.xyy.ebike.management.api.clientobject.TenantAuthCo;
import com.xyy.ebike.management.api.dto.CreateTenantAuthCmd;
import com.xyy.ebike.management.api.query.PageQueryTenantAuthQry;
import com.xyy.ebike.management.api.query.QueryAllTenantAuthQry;
import com.xyy.ebike.management.api.query.TenantIdQry;
import com.xyy.ebike.management.app.TenantAuthService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 23:17
 */
@RestController
public class TenantAuthController implements TenantAuthApi {

    @Autowired
    private TenantAuthService tenantAuthService;

    @JProfiler
    @Override
    public Result<TenantAuthCo> createTenantAuth(@Validated CreateTenantAuthCmd createTenantAuthCmd) {
        TenantAuthCo tenantAuth = tenantAuthService.createTenantAuth(createTenantAuthCmd);
        return ResultHelper.success(tenantAuth);
    }

    @JProfiler
    @Override
    public Result<TenantAuthCo> queryTenantAuth(@Validated TenantIdQry query) {
        TenantAuthCo tenantAuth = tenantAuthService.queryTenantAuthByTenantId(query.getTenantId());
        return ResultHelper.success(tenantAuth);    }

    @JProfiler
    @Override
    public Result<PageDTO<TenantAuthCo>> pageQuery(@Validated PageQueryTenantAuthQry query) {
        PageDTO<TenantAuthCo> page = tenantAuthService.pageQuery(query);
        return ResultHelper.success(page);
    }

    @JProfiler
    @Override
    public Result<List<TenantAuthCo>> queryAllTenantAuth(@Validated QueryAllTenantAuthQry query) {
        List<TenantAuthCo> tenantAuthCoList = tenantAuthService.queryAllTenantAuth();
        return ResultHelper.success(tenantAuthCoList);
    }
}
