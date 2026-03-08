package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.BusAppConfigCo;
import com.xyy.ebike.management.api.dto.BusAppConfigCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 商家端APP数据权限
 *
 * @author wxd
 * @date 2021-11-22 10:33
 */
@FeignClient(name = "ebike-management", contextId = "busAppConfig")
public interface BusAppConfigApi {

    /**
     * 商家端APP新增/修改视图的数据权限
     *
     * @param cmd
     * @return
     */
    @PostMapping("app-data-role/addOrUpdate")
    Result<Boolean> addOrUpdate(@Validated @RequestBody BusAppConfigCmd cmd);

    /**
     * 商家端APP修改视图的数据权限
     *
     * @param cmd
     * @return
     */
    @PostMapping("app-data-role/update")
    Result<Boolean> update(@Validated @RequestBody BusAppConfigCmd cmd);

    /**
     * 通过角色ID获取视图数据权限
     *
     * @param cmd
     * @return
     */
    @PostMapping("app-data-role/get")
    Result<BusAppConfigCo> get(@Validated @RequestBody BusAppConfigCmd cmd);

}
