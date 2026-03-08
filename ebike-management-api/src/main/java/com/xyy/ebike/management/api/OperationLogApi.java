package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.CarSwitchLockLogCo;
import com.xyy.ebike.management.api.clientobject.LogItemCo;
import com.xyy.ebike.management.api.clientobject.OperationLogCo;
import com.xyy.ebike.management.api.dto.LogItemCmd;
import com.xyy.ebike.management.api.dto.OperationLogCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author wxd
 * @date 2021-11-30 11:18
 */
@FeignClient(name = "ebike-management", contextId = "operationLog")
public interface OperationLogApi {

    /**
     * 获取日志
     *
     * @param cmd
     * @return
     */
    @PostMapping("log/page")
    Result<List<OperationLogCo>> page(@RequestBody @Validated OperationLogCmd cmd);

    /**
     * 获取日志事件树
     *
     * @param cmd
     * @return
     */
    @PostMapping("log/eventTree")
    Result<List<LogItemCo>> eventTree(@RequestBody @Validated LogItemCmd cmd);

    /**
     * 车辆开关锁记录
     * @param cmd
     * @return
     */
    @PostMapping("log/carSwitchLockLog")
    Result<List<CarSwitchLockLogCo>> carSwitchLockLog(@RequestBody @Validated OperationLogCmd cmd);


}
