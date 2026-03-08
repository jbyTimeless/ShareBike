package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.TenantCarPackageCo;
import com.xyy.ebike.management.api.dto.TenantCarPackageCmd;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 租户车辆套餐
 *
 * @author wxd
 * @date 2022-01-10 10:48
 */
@FeignClient(name = "ebike-management", contextId = "tenantCarPackage")
public interface TenantCarPackageApi {

    /**
     * 车辆套餐新增-修改也调新增接口，先删除后新增，保留原记录
     *
     * @param cmd
     * @return
     */
    @PostMapping("/tenant/carPackage/add")
    public Result<Boolean> add(@RequestBody @Validated(CreateGroup.class) TenantCarPackageCmd cmd);

    /**
     * 车辆套餐查询
     *
     * @param cmd 入参是租户ID
     * @return
     */
    @PostMapping("/tenant/carPackage/details")
    public Result<TenantCarPackageCo> details(@RequestBody @Validated(QueryGroup.class) TenantCarPackageCmd cmd);

}
