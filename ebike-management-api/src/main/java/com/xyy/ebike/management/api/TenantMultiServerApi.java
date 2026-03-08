package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.TenantMultiServerCo;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.TenantMultiServerCmd;
import com.xyy.ebike.management.api.dto.TenantMultiServerQry;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * 租户中台对应关系
 * @author liu'li'yi
 * @description
 * @date 2022/3/15 20:00
 */
@FeignClient(name = "ebike-management")
public interface TenantMultiServerApi {

    /**
     * 新增
     * @param cmd
     * @return
     */
    @PostMapping("/tenant/tenantMultiServer/create")
    Result<Integer> create(@RequestBody @Validated TenantMultiServerCmd cmd);

    /**
     * 获取所有配置
     * @param cmd
     * @return
     */
    @PostMapping("/tenant/tenantMultiServer/getAllConfig")
    Result<List<TenantMultiServerCo>> getAllConfig(@RequestBody BaseCmd cmd);

    /**
     * 根据租户id获取配置
     * @param cmd
     * @return
     */
    @PostMapping("/tenant/tenantMultiServer/getAllConfigByTenantId")
    Result<TenantMultiServerCo> getAllConfigByTenantId(@RequestBody TenantMultiServerQry cmd);
}
