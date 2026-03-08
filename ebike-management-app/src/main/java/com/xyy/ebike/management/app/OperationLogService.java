package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.CarSwitchLockLogCo;
import com.xyy.ebike.management.api.clientobject.LogItemCo;
import com.xyy.ebike.management.api.clientobject.OperationLogCo;
import com.xyy.ebike.management.api.dto.LogItemCmd;
import com.xyy.ebike.management.api.dto.OperationLogCmd;

import java.util.List;

/**
 * @author wxd
 * @date 2021-11-30 11:18
 */
public interface OperationLogService {
    List<OperationLogCo> page(OperationLogCmd cmd);

    List<LogItemCo> eventTree(LogItemCmd cmd);

    List<CarSwitchLockLogCo> carSwitchLockLog(OperationLogCmd cmd);
}
