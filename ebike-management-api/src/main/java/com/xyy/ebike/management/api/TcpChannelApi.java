package com.xyy.ebike.management.api;


import com.xyy.dto.Result;
import com.xyy.ebike.management.api.co.DevIdCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * TCP通道接口
 * @author JIA BOYAN
 */
@FeignClient(name = "ebike-management", contextId = "tcpChannelApi")
public interface TcpChannelApi {

    @PostMapping("/mgt/main/deleteChannel")
    Result<String> deleteMainMap(@RequestBody DevIdCmd cmd);

    @PostMapping("/mgt/backup/deleteChannel")
    Result<String> deleteBackupMap(@RequestBody DevIdCmd cmd);
}
