package com.xyy.ebike.management.job.handler;

import com.xxl.job.core.handler.annotation.XxlJob;
import com.xyy.ebike.management.app.IBatterySwapCabinetRemoteResultService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

/**
 * @author JIA BOYAN
 * cab远程调度任务
 */
@Slf4j
@Component
@RefreshScope
public class CabRemoteXxljob {

    @Value("${cabinet.clean-data-days:30}")
    private Integer cabinetCleanDataDays;

    @Autowired
    private IBatterySwapCabinetRemoteResultService batterySwapCabinetRemoteResultService;


    @XxlJob("cabRemoteJobHandler")
    public void cabRemoteJobHandler(){
        log.info("cabRemoteJobHandler start");

        try{
            long start = System.currentTimeMillis();

            var result = batterySwapCabinetRemoteResultService.cleanData(cabinetCleanDataDays);
            Integer i = result.get();
            long cost = System.currentTimeMillis() - start;
            log.info("清理{}数量: {}, 耗时: {} ms", "cabinetRemoteResult", i, cost);
        }catch (Exception e){
            log.error("清理{}失败: {}", "cabinetRemoteResult", e.getMessage(), e);
        }
    }


}
