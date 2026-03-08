package com.xyy.ebike.management.job.handler;

import com.xxl.job.core.handler.annotation.XxlJob;
import com.xyy.ebike.management.app.es.dto.*;
import com.xyy.ebike.management.app.es.mapper.*;
import com.xyy.ebike.management.runner.ESRunner;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.common.params.SFunction;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.kernel.BaseEsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

@Slf4j
@Component
@RefreshScope
public class EsXxlJob {

    @Value("${es.battery.clean-data-days:7}")
    private Integer batteryCleanDataDays;

    @Value("${es.swap.clean-data-days:7}")
    private Integer swapCleanDataDays;

    @Autowired
    private DeviceAlarmDataESMapper deviceAlarmDataESMapper;

    @Autowired
    private DeviceBatterySwapCabinetDoorESMapper deviceBatterySwapCabinetDoorESMapper;

    @Autowired
    private BatterySwapCabinetRemoteResultESMapper batterySwapCabinetRemoteResultEsMapper;

    @Autowired
    private DeviceBatteryESMapper deviceBatteryESMapper;

    @Autowired
    private DeviceBatterySwapCabinetESMapper deviceBatterySwapCabinetESMapper;
    @Autowired
    private ESRunner eSRunner;

    @XxlJob("clearEsJob")
    public void clearEsJob(){
        log.info("开始执行ES清理任务...");

        LocalDateTime sixHoursAgo = LocalDateTime.now().minusHours(6);

        LocalDateTime batteryCleanDataDaysAgo = LocalDateTime.now().minusDays(batteryCleanDataDays);

        LocalDateTime swapCleanDataDaysAgo = LocalDateTime.now().minusDays(swapCleanDataDays);


        LocalDateTime oneDayAgo = LocalDateTime.now().minusDays(1);
        LocalDateTime oneMonthAgo = LocalDateTime.now().minusMonths(1);
        // 七天清理一次
        deleteBeforeTime(deviceBatteryESMapper, DeviceBatteryES::getCreateTime, batteryCleanDataDaysAgo, "电池数据");
        // 每月清理一次
        deleteBeforeTime(batterySwapCabinetRemoteResultEsMapper, BatterySwapCabinetRemoteResultES::getCreateTime, swapCleanDataDaysAgo, "换电柜远程上报返回数据");
        // 24小时清理一次
        deleteBeforeTime(deviceAlarmDataESMapper, DeviceAlarmDataES::getCreateTime, oneDayAgo, "上报告警数据");
        deleteBeforeTime(deviceBatterySwapCabinetDoorESMapper, DeviceBatterySwapCabinetDoorES::getCreateTime, swapCleanDataDaysAgo, "上报门数据");
        deleteBeforeTime(deviceBatterySwapCabinetESMapper, DeviceBatterySwapCabinetES::getCreateTime, swapCleanDataDaysAgo, "换电柜数据");

        log.info("ES清理任务完成");
    }

    public <T> void deleteBeforeTime(BaseEsMapper<T> mapper, SFunction<T, ?> timeField, LocalDateTime time, String logName) {
        try{
            long start = System.currentTimeMillis();
            LambdaEsQueryWrapper<T> wrapper = new LambdaEsQueryWrapper<>();
            // 格式化时间
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
            String formattedTime = time.truncatedTo(ChronoUnit.SECONDS).format(formatter);
            wrapper.lt(timeField, formattedTime);
            long deleted = mapper.delete(wrapper);
            long cost = System.currentTimeMillis() - start;
            log.info("清理{}数量: {}, 耗时: {} ms", logName, deleted, cost);
        }catch (Exception e){
            log.error("清理{}失败: {}", logName, e.getMessage(), e);
        }
    }

    @XxlJob("createEsIndex")
    public void createEsIndex() throws Exception {
        eSRunner.run();
    }


}
