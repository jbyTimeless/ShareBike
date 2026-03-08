package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.TenantThirdAuthCo;
import com.xyy.ebike.management.api.dto.CreateTenantThirdAuthCmd;
import com.xyy.ebike.management.api.dto.TenantThirdAuthCmd;
import com.xyy.ebike.management.api.query.PageQueryTenantThirdAuthQry;
import com.xyy.ebike.management.api.query.QueryAllTenantThirdAuthQry;
import com.xyy.ebike.management.api.query.TenantIdQry;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:54
 */
@FeignClient(name = "ebike-management")
public interface TenantThirdAuthApi {

    /**
     * 创建 TenantOAuthAppDetailsCo
     *
     * @param createTenantThirdAuthCmd
     * @return
     */
    @PostMapping("/tenant/tenantThirdAuth/create")
    Result<TenantThirdAuthCo> createTenantThirdAuth(@RequestBody CreateTenantThirdAuthCmd createTenantThirdAuthCmd);

    /**
     * 根据租户ID查询
     *
     * @param query
     * @return
     */
    @PostMapping("/tenant/tenantThirdAuth/query")
    Result<TenantThirdAuthCo> queryTenantThirdAuth(@RequestBody TenantIdQry query);

    /**
     * 分页查询
     *
     * @param query
     * @return
     */
    @PostMapping("/tenant/tenantThirdAuth/pageQuery")
    Result<PageDTO<TenantThirdAuthCo>> pageQuery(@RequestBody PageQueryTenantThirdAuthQry query);

    @PostMapping("/tenant/tenantThirdAuth/queryAll")
    Result<List<TenantThirdAuthCo>> queryAllTenantThirdAuth(@RequestBody QueryAllTenantThirdAuthQry query);


    /**
     * 根据三方登陆类型，获取配置
     *
     * @param cmd
     * @return
     */
    @PostMapping("/tenant/tenantThirdAuth/queryByType")
    Result<TenantThirdAuthCo> queryByType(@RequestBody @Validated TenantThirdAuthCmd cmd);

}
