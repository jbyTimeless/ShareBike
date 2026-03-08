package com.xyy.ebike.management.app.es.service;


import cn.hutool.core.util.IdUtil;
import com.xyy.ebike.management.app.es.dto.*;
import com.xyy.ebike.management.app.es.mapper.*;
import com.xyy.ebike.management.app.utils.MapToObjectConverter;

import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.kernel.BaseEsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @auther JIA BOYAN
 * @date 2025/7/28
 * 异步保存换电柜远程控制结果到 ES
 */
@Slf4j
@Component
public class EsAsyncService {

    /**
     * 能注入尽量注入
     */
    @Autowired
    private DeviceBatteryESMapper deviceBatteryESMapper;

    @Autowired
    private BatterySwapCabinetRemoteResultESMapper batterySwapCabinetRemoteResultESMapper;

    @Autowired
    private DeviceAlarmDataESMapper deviceAlarmDataESMapper;

    @Autowired
    private DeviceBatterySwapCabinetDoorESMapper deviceBatterySwapCabinetDoorESMapper;

    @Autowired
    private DeviceBatterySwapCabinetESMapper deviceBatterySwapCabinetESMapper;
    /**
     * 异步批量保存到 ES
     * @param esList     ES 实体列表
     * @param devId     设备ID（用于日志跟踪）
     * @param txnNo     交易号（用于日志跟踪）
     * @param <T>       实体类型
     */
    @Async("esAsyncExecutor")
    public <T> void asyncSaveBatch(List<T> esList, String devId, String txnNo) {

        if (CollectionUtils.isEmpty(esList)) {
            log.warn("【ES异步保存任务】列表为空，设备ID: {}, 交易号: {}", devId, txnNo);
            return;
        }

        String taskId = IdUtil.fastSimpleUUID();
        long startTime = System.currentTimeMillis();

        log.info("【ES异步保存任务】开始执行，任务ID: {}, 数据量: {}, 设备ID: {}, 交易号: {}",
                taskId, esList.size(), devId, txnNo);

        try {
            Class<?> entityClass = esList.get(0).getClass();
            BaseEsMapper<T> mapper = null;
            if(entityClass.equals(DeviceBatteryES.class)){
                mapper=(BaseEsMapper<T>)deviceBatteryESMapper;
            }else if(entityClass.equals(DeviceBatterySwapCabinetDoorES.class)){
                mapper=(BaseEsMapper<T>)deviceBatterySwapCabinetDoorESMapper;
            } else if (entityClass.equals(DeviceAlarmDataES.class)) {
                mapper=(BaseEsMapper<T>)deviceAlarmDataESMapper;
            }else if(entityClass.equals(BatterySwapCabinetRemoteResultES.class)){
                mapper=(BaseEsMapper<T>)batterySwapCabinetRemoteResultESMapper;
            }
            mapper.insertBatch(esList);

            long executionTime = System.currentTimeMillis() - startTime;
            log.info("【ES异步保存任务】执行成功，任务ID: {}, 设备ID: {}, 交易号: {}, 数据量: {}, 执行时间: {}ms",
                    taskId, devId, txnNo, esList.size(), executionTime);

        } catch (Exception e) {
            log.error("【ES异步保存任务】执行异常，任务ID: {}，设备ID: {}，交易号: {}", taskId, devId, txnNo, e);
        }
    }

    @Async("esAsyncBatteryExecutor")
    public void asyncSaveBatteryAttribute(Map<String, Object> updateFields,Map<String, Object> cellStorage, String devId, String txnNo) {
        if (CollectionUtils.isEmpty(updateFields)) {
            log.warn("【ES异步保存电池属性】属性Map为空，设备ID: {}, 交易号: {}", devId, txnNo);
            return;
        }

        String taskId = IdUtil.fastSimpleUUID();
        long startTime = System.currentTimeMillis();
        log.info("【ES异步保存电池属性】开始执行，任务ID: {}, 设备ID: {}, 交易号: {}", taskId, devId, txnNo);

        try {
            LocalDateTime now = LocalDateTime.now();

            DeviceBatteryES deviceBatteryES = MapToObjectConverter.convert(updateFields, DeviceBatteryES.class);
            deviceBatteryES.setDevId(devId);
            deviceBatteryES.setTxnNo(txnNo);
            deviceBatteryES.setCreateTime(now);
            deviceBatteryES.setUpdateTime(now);
            if(!CollectionUtils.isEmpty(cellStorage)){
                deviceBatteryES.setCellVoltage(cellStorage.values().stream()
                        .map(value -> value != null ? value.toString() : "")
                        .collect(Collectors.joining(",")));
            }

            // 增加计算当前保存时间与上一次的时间差，单位为分钟
            LambdaEsQueryWrapper<DeviceBatteryES> queryWrapper = new LambdaEsQueryWrapper<>();
            queryWrapper.eq(DeviceBatteryES::getDevId, devId)
                    .orderByDesc(DeviceBatteryES::getUpdateTime) // 如果你只维护了一个时间字段也可以换成 createTime
                    .limit(1); // 只取最近一条
            List<DeviceBatteryES> existList = deviceBatteryESMapper.selectList(queryWrapper);
            DeviceBatteryES latestRecord = existList.isEmpty() ? null : existList.get(0);
            if(latestRecord != null){
                LocalDateTime lastUpdateTime = latestRecord.getUpdateTime();
                Long minutesDifference = java.time.Duration.between(lastUpdateTime, now).toMinutes();
                deviceBatteryES.setMinutesSinceLastSave(minutesDifference);
            } else deviceBatteryES.setMinutesSinceLastSave(0L);

            Integer success = deviceBatteryESMapper.insert(deviceBatteryES);

            if (success > 0) {
                long executionTime = System.currentTimeMillis() - startTime;
                log.info("【ES异步保存电池属性】执行成功，任务ID: {}, 设备ID: {}, 交易号: {}, 执行时间: {}ms",
                        taskId, devId, txnNo, executionTime);
            } else {
                log.error("【ES异步保存电池属性】执行失败，任务ID: {}, 设备ID: {}, 交易号: {}",
                        taskId, devId, txnNo);
            }
        } catch (Exception e) {
            log.error("【ES异步保存电池属性】执行异常，任务ID: {}, 设备ID: {}, 交易号: {}",
                    taskId, devId, txnNo, e);
        }
    }

    @Async("esDTOAsyncExecutor")
    public <T> void asyncSaveDTO(T dto, String devId, String txnNo) {
        if (dto == null) {
            log.warn("【ES异步保存DTO】DTO为空，设备ID: {}, 交易号: {}", devId, txnNo);
            return;
        }

        String taskId = IdUtil.fastSimpleUUID();
        long startTime = System.currentTimeMillis();
        log.info("【ES异步保存DTO】开始执行，任务ID: {}, 设备ID: {}, 交易号: {}", taskId, devId, txnNo);

        try {
            Class<?> entityClass = dto.getClass();
            BaseEsMapper<T> mapper = null;
            if(entityClass.equals(DeviceBatteryES.class)){
                mapper=(BaseEsMapper<T>)deviceBatteryESMapper;
            }else if(entityClass.equals(DeviceBatterySwapCabinetES.class)){
                mapper=(BaseEsMapper<T>)deviceBatterySwapCabinetESMapper;
            }

            Integer result = mapper.insert(dto);

            if (result > 0) {
                long executionTime = System.currentTimeMillis() - startTime;
                log.info("【ES异步保存DTO】执行成功，任务ID: {}, 设备ID: {}, 交易号: {}, 执行时间: {}ms",
                        taskId, devId, txnNo, executionTime);
            }
            else {
                log.error("【ES异步保存DTO】执行失败，任务ID: {}, 设备ID: {}, 交易号: {}",
                        taskId, devId, txnNo);
            }
        } catch (Exception e) {
            log.error("【ES异步保存DTO】执行异常，任务ID: {}, 设备ID: {}, 交易号: {}",
                    taskId, devId, txnNo, e);
        }
    }
}