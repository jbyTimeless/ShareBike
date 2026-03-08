package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.ztBattery;

import com.alibaba.fastjson.JSONObject;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/8/31 14:07
 */
@FeignClient(name = "ztBattery",url = "${third-server.ztBattery.url:https://www.ztdlplat.com}")
public interface ZtBatteryFeign {


    /**
     * 中天电池订阅
     * @param cmd
     * @return
     */
    @PostMapping("api/open/subscribe")
    JSONObject subscribe(@RequestBody ZtBatterySubscribeCmd cmd);

}
