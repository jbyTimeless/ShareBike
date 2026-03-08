package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.dto.UserMenuCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 便捷导航
 *
 * @author wxd
 * @date 2022-02-21 10:10
 */
@FeignClient(name = "ebike-management", contextId = "userMune")
public interface UserMenuApi {

    @PostMapping("user-menu/save")
    Result<Boolean> save(@RequestBody @Validated UserMenuCmd cmd);

}
