package com.xyy.ebike.management.api;


import com.xyy.ebike.management.api.entity.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;


/**
 * 电池TCP接口
 *
 * @author JIA BOYAN
 * @date 2025-6-20 14:02
 */
import java.util.List;
import java.util.Map;
@FeignClient(name = "ebike-management", contextId = "BatteryTcpApi")
public interface BatteryTcpApi {

    @PostMapping("/tcp/battery/login")
    Result login(Map<String, Object> messageMap);

    @PostMapping("/tcp/battery/attributeEscalation")
    Result attributeEscalation(Map<String, Object> messageMap);

    @PostMapping("/tcp/battery/alarmReporting")
    Result alarmReporting(Map<String, Object> messageMap);


}
