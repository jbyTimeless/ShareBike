package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.TenantIotPlatformCo;
import com.xyy.ebike.management.api.dto.CreateTenantIotPlatformCmd;
import com.xyy.ebike.management.api.query.QueryAllTenantIotPlatformQry;
import com.xyy.ebike.management.api.query.QueryTenantIotPlatformQry;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "ebike-management")
public interface TenantIotPlatformApi {

    /**
     * 创建 租户和IOT平台绑定关系
     * @param createTenantIotPlatformCmd
     * @return
     */
    @PostMapping("/tenant/tenantIotPlatform/create")
    Result<TenantIotPlatformCo> createTenantIotPlatform(@RequestBody CreateTenantIotPlatformCmd createTenantIotPlatformCmd);

    /**
     * 查询租户和IOT平台绑定关系
     * @param query
     * @return
     */
    @PostMapping("/tenant/tenantIotPlatform/query")
    Result<TenantIotPlatformCo> queryTenantIotPlatform(@RequestBody QueryTenantIotPlatformQry query);

    /**
     * 查询所有租户和IOT平台绑定关系
     * @param query
     * @return
     */
    @PostMapping("/tenant/tenantIotPlatform/queryAll")
    Result<List<TenantIotPlatformCo>> queryAllTenantIotPlatform(@RequestBody QueryAllTenantIotPlatformQry query);

}
