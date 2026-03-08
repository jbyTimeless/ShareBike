package com.xyy.ebike.management.app;


import com.baomidou.mybatisplus.extension.service.IService;
import com.xyy.ebike.management.api.dataobject.BatterySwapCabinetRemoteResultDO;
import org.springframework.scheduling.annotation.Async;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

public interface IBatterySwapCabinetRemoteResultService extends IService<BatterySwapCabinetRemoteResultDO> {


    @Async("remoteControlResultExecutor")
    void asyncDeliverRemoteResult(Map<String, Object> messageMap);

    @Async("remoteControlResultExecutor")
    CompletableFuture<Integer> cleanData(Integer cabinetCleanDataDays);

}
