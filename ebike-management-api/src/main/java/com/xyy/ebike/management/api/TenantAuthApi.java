package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.TenantAuthCo;
import com.xyy.ebike.management.api.dto.CreateTenantAuthCmd;
import com.xyy.ebike.management.api.query.PageQueryTenantAuthQry;
import com.xyy.ebike.management.api.query.QueryAllTenantAuthQry;
import com.xyy.ebike.management.api.query.TenantIdQry;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:54
 */
@FeignClient(name = "ebike-management")
public interface TenantAuthApi {

    /**
     * 创建 TenantAuthCo
     * @param createTenantAuthCmd
     * @return
     */
    @PostMapping("/tenant/tenantAuth/create")
    Result<TenantAuthCo> createTenantAuth(@RequestBody CreateTenantAuthCmd createTenantAuthCmd);
    /**
     * 根据租户ID查询
     * @param query
     * @return
     */
    @PostMapping("/tenant/tenantAuth/query")
    Result<TenantAuthCo> queryTenantAuth(@RequestBody TenantIdQry query);

    /**
     * 分页查询
     * @param query
     * @return
     */
    @PostMapping("/tenant/tenantAuth/pageQuery")
    Result<PageDTO<TenantAuthCo>> pageQuery(@RequestBody PageQueryTenantAuthQry query);


    /**
     * 查询所有 租户认证 信息
     * @param query
     * @return
     */
    @PostMapping("/tenant/tenantAuth/queryAll")
    Result<List<TenantAuthCo>> queryAllTenantAuth(@RequestBody QueryAllTenantAuthQry query);

}
