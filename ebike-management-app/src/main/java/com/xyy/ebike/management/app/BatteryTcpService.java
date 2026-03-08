package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.entity.Result;

import java.util.Map;
/**
 * @author JIA BOYAN
 * @date 2025/8/31
 */
public interface BatteryTcpService {


    Result login(Map<String, Object> messageMap);

    Result attributeEscalation(Map<String, Object> messageMap);

    Result alarmReporting(Map<String, Object> messageMap);

}
