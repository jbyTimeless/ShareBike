package com.xyy.ebike.management.job.handler;

import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import com.xyy.ebike.management.app.IDeviceAlarmDataService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.util.UUID;

/**
 * 设备告警数据定时清理任务
 * 使用Spring @Scheduled注解实现定时调度
 * @author JIA BOYAN
 * @date 2025/7/18
 */
@Component
@Slf4j
public class DeviceAlarmDataCleanJob {
    @Autowired
    private IDeviceAlarmDataService deviceAlarmDataService;
    /**
     * 清理多少天前的数据，可通过配置文件覆盖
     */
    @Value("${device.alarm.clean.days:7}")
    private int cleanDays;
    /**
     * Cron表达式，控制任务执行时间，可通过配置文件覆盖
     */
    @Value("${device.alarm.clean.cron:0 0 2 * * ?}") // 默认每天凌晨2点执行
    private String cleanCron;
    /**
     * 定时清理t_management_device_alarm_data表中过期数据
     * 使用@Scheduled注解和配置的Cron表达式控制执行时间
     */
    @Scheduled(cron = "${device.alarm.clean.cron:0 0 2 * * ?}")
    @Transactional(rollbackFor = Exception.class)
    public void cleanDeviceAlarmData() {
        // 生成唯一追踪ID，用于链路追踪和日志关联
        String traceId = UUID.randomUUID().toString().replace("-", "");
        log.info("开始执行设备告警数据清理任务，traceId: {}", traceId);

        try {
            // 计算清理的时间点：当前时间减去配置的天数
            LocalDateTime cleanTimePoint = LocalDateTime.now().minusDays(cleanDays);
            log.info("清理{}天前的数据，时间点: {}", cleanDays, cleanTimePoint.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            int totalDeleted = 0;  // 累计删除记录数

            totalDeleted = deviceAlarmDataService.deleteExpiredData(cleanTimePoint);

            log.info("traceId: {}, 清理设备告警数据任务结束，总共删除{}条记录", traceId, totalDeleted);

        } catch (Exception e) {
            // 记录异常信息
            log.error("清理设备告警数据异常", e);
        }
    }
}