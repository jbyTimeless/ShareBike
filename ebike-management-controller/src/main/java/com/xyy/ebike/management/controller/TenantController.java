package com.xyy.ebike.management.controller;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.JsonUtils;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.TenantApi;
import com.xyy.ebike.management.api.clientobject.TenantCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.*;
import com.xyy.ebike.management.app.TenantService;
import com.xyy.ebike.management.common.appconfig.ApiDomain;
import com.xyy.ebike.management.common.appconfig.TenantDomainConfig;
import com.xyy.ebike.management.common.config.ApplicationProperties;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 23:16
 */
@RestController
public class TenantController implements TenantApi {

    @Autowired
    private TenantService tenantClientService;

    @Resource
    private ApplicationProperties applicationProperties;

    @Override
    public Result<TenantCo> createTenant(@Validated CreateTenantCmd createTenantCmd) {
        TenantCo tenantCo = tenantClientService.createTenant(createTenantCmd);
        return ResultHelper.success(tenantCo);
    }

    @Override
    public Result<TenantCo> queryTenantByDomain(@Validated QueryTenantByDomainQry query) {
        TenantCo tenantCo = tenantClientService.queryTenantByDomain(query.getDomain());
        return ResultHelper.success(tenantCo);
    }

    @Override
    public Result<TenantCo> queryTenant(@Validated TenantIdQry query) {
        TenantCo tenantCo = tenantClientService.queryTenantByTenantId(query.getTenantId());
        return ResultHelper.success(tenantCo);
    }

    @Override
    public Result<PageDTO<TenantCo>> pageQuery(@Validated PageQueryTenantQry query) {
        PageDTO<TenantCo> page = tenantClientService.pageQuery(query);
        return ResultHelper.success(page);
    }

    @Override
    public Result<List<TenantCo>> queryAllTenant(QueryAllTenantQry query) {
        List<TenantCo> list = tenantClientService.queryAll(query);
        return ResultHelper.success(list);
    }

    @Override
    public Result<List<TenantCo>> getAllSubTenant(BaseCmd cmd) {
        List<TenantCo> list = tenantClientService.getAllSubTenant(cmd);
        return ResultHelper.success(list);
    }

    @Override
    public Result<List<SimpleTenantCO>> selectPhoneTenants(@Validated PhoneQuery query) {
        List<SimpleTenantCO> phoneTenants = this.tenantClientService.selectPhoneTenants(query.getPhone(),query.getPassword());
        return ResultHelper.success(phoneTenants);
    }

    @Override
    public Result<Boolean> update(TenantUpdateCmd cmd) {
        return ResultHelper.success(tenantClientService.update(cmd));
    }

    @Override
    public Result<String> getRootId(BaseCmd cmd) {
        return ResultHelper.success(applicationProperties.getRootTenant());
    }

    public Result<AppConfigCO> appConfig(BaseCmd cmd){
        AppConfigCO appConfig = tenantClientService.selectAppConfig(CommandContextHolder.getTenantId());
        if(appConfig==null){
            appConfig = defaultAppConfig(CommandContextHolder.getTenantId());
        }
        TenantDomainConfig tenantDomainConfig = applicationProperties.getApiDomain();
        ApiDomain apiDomain = tenantDomainConfig.getApiDomain(CommandContextHolder.getTenantId());
        appConfig.setClientDomain(apiDomain.getClientDomain());
        appConfig.setBusinessDomain(apiDomain.getBusinessDomain());
        return ResultHelper.success(appConfig);
    }


    public Result<AppConfigCO> setAppConfig(TenantAppConfigCmd cmd){
        String tenantId = cmd.getCommandContext().getTenantId();
        String json = cmd.getJson();
        if(StringUtils.isEmpty(tenantId) || StringUtils.isEmpty(json)){
            return ResultHelper.paramError("租户ID 或者配置为空");
        }
        this.tenantClientService.setAppConfig(tenantId,json);
        return ResultHelper.success(JsonUtils.fromJson(json,AppConfigCO.class));
    }

    private AppConfigCO defaultAppConfig(String tenantId){
        AppConfigCO appConfig = new AppConfigCO();
        appConfig.setTenantId(tenantId);
        appConfig.setTenantName("租户-"+tenantId);
        appConfig.setTheme(new AppThemeCO());
        return appConfig;
    }

    @Override
    public Result<List<String>> ignore(BaseCmd cmd) {
        return ResultHelper.success(tenantClientService.ignore(cmd));
    }
}
