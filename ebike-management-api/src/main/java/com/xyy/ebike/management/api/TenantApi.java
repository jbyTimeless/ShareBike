package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.TenantCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/11/26 16:10
 */
@FeignClient(name = "ebike-management")
public interface TenantApi {

    /**
     * 创建租户-
     *
     * @param createTenantCmd
     * @return
     */
    @PostMapping("/tenant/create")
    Result<TenantCo> createTenant(@RequestBody CreateTenantCmd createTenantCmd);

    /**
     * 根据域名查询租户
     *
     * @param query
     * @return
     */
    @PostMapping("/tenant/queryTenantByDomain")
    Result<TenantCo> queryTenantByDomain(@RequestBody QueryTenantByDomainQry query);

    /**
     * 根据租户ID查询
     *
     * @param query
     * @return
     */
    @PostMapping("/tenant/query")
    Result<TenantCo> queryTenant(@RequestBody TenantIdQry query);

    /**
     * 分页查询租户
     *
     * @param query
     * @return
     */
    @PostMapping("/tenant/pageQuery")
    Result<PageDTO<TenantCo>> pageQuery(@RequestBody PageQueryTenantQry query);

    @PostMapping("/tenant/queryAll")
    Result<List<TenantCo>> queryAllTenant(@RequestBody QueryAllTenantQry query);

    /**
     * 获取所有分部租户信息
     *
     * @param cmd
     * @return
     */
    @PostMapping("/tenant/getAllSubTenant")
    Result<List<TenantCo>> getAllSubTenant(@RequestBody @Validated BaseCmd cmd);

    /**
     * @param query
     * @return
     */
    @PostMapping("/tenant/selectPhoneTenants")
    Result<List<SimpleTenantCO>> selectPhoneTenants(@RequestBody PhoneQuery query);

    /**
     * 租户基本信息修改
     *
     * @param cmd
     * @return
     */
    @PostMapping("/tenant/update")
    Result<Boolean> update(@RequestBody TenantUpdateCmd cmd);

    /**
     * 获取总部租户id
     *
     * @param cmd
     * @return
     */
    @PostMapping("/tenant/getRootId")
    Result<String> getRootId(@RequestBody BaseCmd cmd);

    /**
     * 获取app配置
     *
     * @param cmd
     * @return
     */
    @PostMapping("/tenant/appConfig")
    Result<AppConfigCO> appConfig(@RequestBody @Validated BaseCmd cmd);


    /**
     * 设置app配置
     *
     * @param cmd
     * @return
     */
    @PostMapping("/tenant/setAppConfig")
    Result<AppConfigCO> setAppConfig(@RequestBody @Validated TenantAppConfigCmd cmd);

    /**
     * 忽略的租户id
     *
     * @param cmd
     * @return
     */
    @PostMapping("/tenant/ignore")
    Result<List<String>> ignore(@RequestBody @Validated BaseCmd cmd);

}






























