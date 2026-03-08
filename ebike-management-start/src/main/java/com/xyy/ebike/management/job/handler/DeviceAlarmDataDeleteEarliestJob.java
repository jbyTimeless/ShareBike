package com.xyy.ebike.management.job.handler;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.ebike.management.api.dataobject.DeviceAlarmDataDO;
import com.xyy.ebike.management.app.IDeviceAlarmDataService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

/**
 * 设备告警数据定时删除最早记录任务
 * 每5秒执行一次，删除create_time最早的一条记录
 * 测试用，别开注解
 */
//TODO 测试的，没必要用
//@Component
@Slf4j
public class DeviceAlarmDataDeleteEarliestJob {

    //@Autowired
    private IDeviceAlarmDataService deviceAlarmDataService;

    /**
     * 每5秒执行一次的定时任务
     * 注意：生产环境慎用，可能影响数据库性能
     */
    @Scheduled(fixedRate = 5000) // 每5秒执行一次
    @Transactional(rollbackFor = Exception.class)
    public void deleteEarliestRecord() {
        // 生成唯一追踪ID，用于链路追踪和日志关联
        String traceId = UUID.randomUUID().toString().replace("-", "");
        log.info("开始执行删除最早告警记录任务，traceId: {}", traceId);

        try {
            // 查询最早的一条记录
            LambdaQueryWrapper<DeviceAlarmDataDO> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.orderByAsc(DeviceAlarmDataDO::getCreateTime)
                    .last("LIMIT 1");
            List<DeviceAlarmDataDO> earliestRecords = deviceAlarmDataService.list(queryWrapper);

            if (earliestRecords != null && !earliestRecords.isEmpty()) {
                DeviceAlarmDataDO earliestRecord = earliestRecords.get(0);
                // 删除最早的记录
                boolean success = deviceAlarmDataService.removeById(earliestRecord.getId());

                if (success) {
                    log.info("traceId: {}, 成功删除最早告警记录，create_time: {}",
                            traceId,
                            earliestRecord.getCreateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                } else {
                    log.warn("traceId: {}, 删除最早告警记录失败，ID: {}", traceId, earliestRecord.getId());
                }
            } else {
                log.info("traceId: {}, 没有找到需要删除的告警记录", traceId);
            }

        } catch (Exception e) {
            // 记录异常信息
            log.error("删除最早告警记录异常", e);
        }
    }
}