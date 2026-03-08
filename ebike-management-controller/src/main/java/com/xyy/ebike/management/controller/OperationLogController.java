package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.OperationLogApi;
import com.xyy.ebike.management.api.clientobject.CarSwitchLockLogCo;
import com.xyy.ebike.management.api.clientobject.LogItemCo;
import com.xyy.ebike.management.api.clientobject.OperationLogCo;
import com.xyy.ebike.management.api.dto.LogItemCmd;
import com.xyy.ebike.management.api.dto.OperationLogCmd;
import com.xyy.ebike.management.app.OperationLogService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author wxd
 * @date 2021-11-30 11:22
 */
@RestController
public class OperationLogController implements OperationLogApi {
    @Resource
    private OperationLogService operationLogService;

    @JProfiler
    @Override
    public Result<List<OperationLogCo>> page(OperationLogCmd cmd) {
        return ResultHelper.success(operationLogService.page(cmd));
    }

    @Override
    public Result<List<LogItemCo>> eventTree(LogItemCmd cmd) {
        return ResultHelper.success(operationLogService.eventTree(cmd));
    }

    @Override
    public Result<List<CarSwitchLockLogCo>> carSwitchLockLog(OperationLogCmd cmd){
        return ResultHelper.success(operationLogService.carSwitchLockLog(cmd));
    }

}
