package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.dto.DeviceCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 设备服务
 *
 * @author wxd
 * @date 2021-11-18 14:53
 */
@FeignClient(name = "ebike-management", contextId = "device")
public interface DeviceApi {

    /**
     * 设备入库
     *
     * @param cmd
     * @return
     */
    @PostMapping("device/saveOrUpdate")
    Result<Boolean> saveOrUpdate(@RequestBody @Validated DeviceCmd cmd);
}
