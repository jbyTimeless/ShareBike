package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.TenantThirdAuthApi;
import com.xyy.ebike.management.api.clientobject.TenantThirdAuthCo;
import com.xyy.ebike.management.api.dto.CreateTenantThirdAuthCmd;
import com.xyy.ebike.management.api.dto.TenantThirdAuthCmd;
import com.xyy.ebike.management.api.query.PageQueryTenantThirdAuthQry;
import com.xyy.ebike.management.api.query.QueryAllTenantThirdAuthQry;
import com.xyy.ebike.management.api.query.TenantIdQry;
import com.xyy.ebike.management.app.TenantThirdAuthService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 23:16
 */
@RestController
public class TenantThirdAuthController implements TenantThirdAuthApi {

    @Autowired
    private TenantThirdAuthService tenantThirdAuthService;

    @JProfiler
    @Override
    public Result<TenantThirdAuthCo> createTenantThirdAuth(@Validated CreateTenantThirdAuthCmd createTenantThirdAuthCmd) {
        TenantThirdAuthCo tenantThirdAuth = tenantThirdAuthService.createTenantThirdAuth(createTenantThirdAuthCmd);
        return ResultHelper.success(tenantThirdAuth);
    }

    @JProfiler
    @Override
    public Result<TenantThirdAuthCo> queryTenantThirdAuth(@Validated TenantIdQry query) {
        TenantThirdAuthCo tenantThirdAuth = tenantThirdAuthService.queryTenantThirdAuthByTenantId(query.getTenantId());
        return ResultHelper.success(tenantThirdAuth);
    }

    @JProfiler
    @Override
    public Result<PageDTO<TenantThirdAuthCo>> pageQuery(@Validated PageQueryTenantThirdAuthQry query) {
        PageDTO<TenantThirdAuthCo> page = tenantThirdAuthService.pageQuery(query);
        return ResultHelper.success(page);
    }

    @JProfiler
    @Override
    public Result<List<TenantThirdAuthCo>> queryAllTenantThirdAuth(QueryAllTenantThirdAuthQry query) {
        List<TenantThirdAuthCo> tenantThirdAuthCoList = tenantThirdAuthService.queryAllTenantThirdAuth();
        return ResultHelper.success(tenantThirdAuthCoList);
    }

    @JProfiler
    @Override
    public Result<TenantThirdAuthCo> queryByType(TenantThirdAuthCmd cmd) {
        return ResultHelper.success(tenantThirdAuthService.queryByType(cmd.getThirdType()));
    }
}
