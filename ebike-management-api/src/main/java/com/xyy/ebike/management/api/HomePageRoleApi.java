package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.HomePageRoleCO;
import com.xyy.ebike.management.api.dto.HomePageRoleCmd;
import com.xyy.ebike.management.api.dto.IdCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName HomePageRoleApi.java
 * @Description
 * @createTime 2022年01月13日 17:45:00
 */
@FeignClient(name = "ebike-management", contextId = "homePageRole")
public interface HomePageRoleApi {
    @PostMapping("/home/page/role/addOrUpdate")
    Result<Boolean> addOrUpdate(@RequestBody @Validated HomePageRoleCmd cmd);

    @PostMapping("/home/page/role/getByRoleId")
    Result<HomePageRoleCO> getByRoleId(@RequestBody IdCmd cmd);
}
