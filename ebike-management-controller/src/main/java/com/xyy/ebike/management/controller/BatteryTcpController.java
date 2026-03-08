package com.xyy.ebike.management.controller;

import com.xyy.ebike.management.api.BatteryTcpApi;
import com.xyy.ebike.management.api.entity.Result;
import com.xyy.ebike.management.app.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RestController;


import java.time.LocalDateTime;
import java.util.*;

/**
 * @author JIA BOYAN
 * date 2025/06/20
 * @Description TODO
 */
@Slf4j
@RestController
@RequiredArgsConstructor
public class BatteryTcpController implements BatteryTcpApi {

    private final BatteryTcpService batteryTcpService;

    @Transactional(rollbackFor = Exception.class)  // 新增事务注解
    @Override
    public Result login(Map<String, Object> messageMap) {
        return batteryTcpService.login(messageMap);
    }

    @Transactional
    @Override
    public Result attributeEscalation(Map<String, Object> messageMap) {
        return batteryTcpService.attributeEscalation(messageMap);
    }


    @Override
    public Result alarmReporting(Map<String, Object> messageMap) {
        return batteryTcpService.alarmReporting(messageMap);
    }

}


