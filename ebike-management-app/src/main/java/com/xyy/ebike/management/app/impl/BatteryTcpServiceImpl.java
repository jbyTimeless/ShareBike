package com.xyy.ebike.management.app.impl;


import com.alibaba.fastjson.JSON;
import com.xyy.ebike.management.api.co.BatteryRemoteControlCo;
import com.xyy.ebike.management.api.co.ConfigQueryCmd;
import com.xyy.ebike.management.api.dataobject.DeviceAlarmDataDO;
import com.xyy.ebike.management.api.dataobject.DeviceBaseInfoDO;
import com.xyy.ebike.management.api.dataobject.DeviceBatteryDO;
import com.xyy.ebike.management.api.dataobject.DeviceSignalMapDO;
import com.xyy.ebike.management.api.entity.Result;
import com.xyy.ebike.management.app.*;
import com.xyy.ebike.management.app.async.BatteryAsyncService;
import com.xyy.ebike.management.app.es.dto.DeviceAlarmDataES;
import com.xyy.ebike.management.app.es.service.EsAsyncService;
import com.xyy.ebike.management.app.mapper.BatteryCodeParser;
import com.xyy.ebike.management.app.mapper.DeviceSignalMapper;
import com.xyy.ebike.management.app.netty.ChannelManager;
import com.xyy.ebike.management.common.constant.DeviceTcpMsgContent;
import com.xyy.redis.RedisMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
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
public class BatteryTcpServiceImpl implements BatteryTcpService {

    private final IDeviceBaseInfoService deviceBaseInfoService;

    private final IDeviceAlarmDataService deviceAlarmDataService;

    private final IDeviceBatteryService deviceBatteryService;


    private final DeviceSignalMapper deviceSignalMapper;


    private final RedisMapper redisMapper;

    private final IDeviceBatteryCellVoltageService deviceBatteryCellVoltageService;

    private final EsAsyncService esAsyncService;

    private final IDeviceSignalService deviceSignalService;

    private final BatteryAsyncService batteryAsyncService;


    @Transactional(rollbackFor = Exception.class)  // 新增事务注解
    @Override
    public Result login(Map<String, Object> messageMap) {
        String devId = null;
        Integer msgType = null;
        Long txnNo = null;
        String imsi = null;
        String imei = null;
        String batteryStatus = null;
        String hardVersion = null;
        String softVersion = null;
        String protocolVersion = null;
        Integer devType = null;
        try {
            devId = String.valueOf(messageMap.get("devId"));
            devType=Integer.valueOf(String.valueOf(messageMap.get("devType")));
            msgType = DeviceTcpMsgContent.LOGIN_RETURN;


            txnNo = Optional.of(Long.valueOf(String.valueOf(messageMap.get("txnNo")))).map(Long.class::cast).orElse(System.currentTimeMillis());


            imsi = Optional.ofNullable(messageMap.get("imsi")).map(String.class::cast).orElse(null);

            imei = Optional.ofNullable(messageMap.get("imei")).map(String.class::cast).orElse( null);

            hardVersion = Optional.ofNullable(messageMap.get("hardVersion")).map(String.class::cast).orElse(null);
            softVersion = Optional.ofNullable(messageMap.get("softVersion")).map(String.class::cast).orElse(null);
            protocolVersion = Optional.ofNullable(messageMap.get("protocolVersion")).map(String.class::cast).orElse(null);


            batteryStatus = Optional.ofNullable(String.valueOf(messageMap.get("batteryStatus"))).map(String.class::cast).orElse("0");
        } catch (Exception e) {
            return Result.error("登录数据传入异常");
        }
        DeviceBaseInfoDO deviceLogin = deviceBaseInfoService.selectByDevId(devId);
        if (deviceLogin == null) {
            //插入
            DeviceBaseInfoDO deviceBaseInfoDO = new DeviceBaseInfoDO();
            deviceBaseInfoDO.setDevId(devId);
            deviceBaseInfoDO.setDevType(devType);
            deviceBaseInfoDO.setImsi(imsi);
            deviceBaseInfoDO.setHardwareVersion(hardVersion);
            deviceBaseInfoDO.setSoftwareVersion(softVersion);
            deviceBaseInfoDO.setProtocolVersion(protocolVersion);
            deviceBaseInfoDO.setImei(imei);

            deviceBaseInfoService.insert(deviceBaseInfoDO);

            DeviceBatteryDO deviceBatteryDO = new DeviceBatteryDO();
            deviceBatteryDO.setDevId(devId);
            deviceBatteryDO.setTxnNo(txnNo);
            deviceBatteryDO.setCreateTime(LocalDateTime.now());
            deviceBatteryDO.setBatteryStatus(batteryStatus);

            deviceBatteryDO.setBatteryType(BatteryCodeParser.parseBatteryType(devId));
            deviceBatteryService.insert(deviceBatteryDO);

        } else {
            //更新
            deviceLogin.setImei(imei);
            deviceLogin.setImsi(imsi);
            deviceLogin.setHardwareVersion(hardVersion);
            deviceLogin.setSoftwareVersion(softVersion);
            deviceLogin.setProtocolVersion(protocolVersion);
            deviceBaseInfoService.updateById(deviceLogin);
        }

        return Result.success(msgType, devId, txnNo);
    }

    @Transactional
    @Override
    public Result attributeEscalation(Map<String, Object> messageMap) {

        String devId = null;
        List<?> rawList = null;
        Long txnNo = null;
        Integer isFull = null;
        try {
            devId = String.valueOf(messageMap.get("devId"));
            rawList = (List<?>) messageMap.get("attrList");

            txnNo = Optional.of(Long.valueOf(String.valueOf(messageMap.get("txnNo")))).map(Long.class::cast).orElse(System.currentTimeMillis());
            isFull=Optional.ofNullable(messageMap.get("isFull")).map(Integer.class::cast).orElse(null);
        } catch (Exception e) {
            log.error("属性解析处理异常: {}", e.getMessage());
            return Result.error("属性解析异常");
        }

        try {

            Set<String> cellNames = new HashSet<>();

            Set<String> missingSignals = new HashSet<>();

            Map<String, Object> cellStorage = new HashMap<>(); // 收集电芯更新数据

            Map<String, Object> updateFields = new HashMap<>(); // 收集所有需要更新的字段

            if(txnNo != null){
                updateFields.put("txn_no",txnNo);
            }

            // 3. 分离电芯处理和其他信号处理
            rawList.stream()
                    .filter(obj -> obj instanceof Map)
                    .forEach(obj -> {
                        Map<?, ?> map = (Map<?, ?>) obj;
                        String signalId = (String) map.get("id");
                        // 电芯信号处理
                        if (signalId != null && signalId.startsWith("011170") && signalId.length() >= 8) {
                            String cellId = signalId.substring(6, 8);
                            cellNames.add(cellId);
                            cellStorage.put(cellId, map.get("value")); // 收集到Map
                        } else{
                            Optional.ofNullable(deviceSignalService.selectFieldBySignalId(signalId))
                                    //.map(DeviceSignalMapDO::getField)
                                    .ifPresentOrElse(
                                            field -> updateFields.put(field, map.get("value")),
                                            () -> missingSignals.add(signalId)
                                    );
                        }
                    });

            //TODO 批量保存电芯
            if(!cellNames.isEmpty()){
                deviceBatteryCellVoltageService.saveIfNotExist(devId,cellNames);
            }


            if (!updateFields.isEmpty()) {
                deviceBatteryService.batchUpdateAttributes(devId, updateFields);
            }

            //TODO 更新逻辑不要全删除
            // 批量更新电芯电压（新增代码）
            if (!cellStorage.isEmpty()) {
                //deviceBatteryCellVoltageService.deleteAllCellByDevId(devId);

                //deviceBatteryCellVoltageService.saveBatchByMap(devId,cellStorage,txnNo);

                deviceBatteryCellVoltageService.saveCellVoltage(devId,cellStorage,txnNo);
            }
            // 记录无效信号量
            if (!missingSignals.isEmpty()) {
                log.warn("无效信号量: {}", String.join(",", missingSignals));
            }

            if(!updateFields.isEmpty()){
                esAsyncService.asyncSaveBatteryAttribute(updateFields,cellStorage,devId,String.valueOf(txnNo));
            }


        } catch (Exception e) {
            log.error("属性上报处理异常: {}", e.getMessage());
            return Result.error("属性上报异常");
        }

        //异步方法，当电池电量在70 50 30 10的时候，发信息给对应用户微信
        //batteryAsyncService.batteryCheckSoc(messageMap);


        return Result.success(
                DeviceTcpMsgContent.ATTRIBUTE_ESCALATION_RETURN,
                devId,
                txnNo
        );
    }


    @Override
    public Result alarmReporting(Map<String, Object> messageMap) {
        List<?> rawList = null;

        String devId = null;
        Integer msgType = DeviceTcpMsgContent.ALARM_REPORTING_RETURN;
        Long txnNo = null;

        try {
            devId = String.valueOf(messageMap.get("devId"));
            rawList = (List<?>) messageMap.get("alarmList");

            txnNo = Optional.of(Long.valueOf(String.valueOf(messageMap.get("txnNo")))).map(Long.class::cast).orElse(System.currentTimeMillis());


        } catch (Exception e) {
            log.error("属性解析处理异常: {}", e.getMessage());
            return Result.error("属性解析异常");
        }
        List<DeviceAlarmDataDO> alarmDataDTOList = new ArrayList<>();

        List<DeviceAlarmDataES> esList = new ArrayList<>();

        if (rawList != null && !rawList.isEmpty()) {
            for (Object item : rawList) {
                if (item instanceof Map) {
                    Map<String, Object> alarmMap = (Map<String, Object>) item;
                    DeviceAlarmDataDO alarmDataDTO = new DeviceAlarmDataDO();

                    // 设置告警信息
// 设置告警信息
                    alarmDataDTO.setSignalId(Optional.ofNullable(alarmMap.get("id")).map(String.class::cast).orElse(null));
                    alarmDataDTO.setAlarmTime(
                            Optional.ofNullable(alarmMap.get("alarmTime"))
                                    .filter(value -> value instanceof Number)
                                    .map(value -> ((Number) value).longValue())
                                    .orElse(null)
                    );

                    alarmDataDTO.setAlarmDesc(Optional.ofNullable(alarmMap.get("alarmDesc")).map(String.class::cast).orElse(null));
                    alarmDataDTO.setAlarmFlag(Optional.ofNullable(alarmMap.get("alarmFlag")).map(Integer.class::cast).orElse(null));
                    alarmDataDTO.setDoorId(Optional.ofNullable(alarmMap.get("doorId")).map(Integer.class::cast).orElse(null));
                    alarmDataDTO.setBatteryId(Optional.ofNullable(alarmMap.get("batteryId")).map(String.class::cast).orElse(null));
                    alarmDataDTO.setUserId(Optional.ofNullable(alarmMap.get("userId")).map(String.class::cast).orElse(null));

                    // 设置公共信息
                    alarmDataDTO.setDevId(devId);
                    alarmDataDTO.setTxnNo(txnNo);
                    alarmDataDTO.setCreateTime(LocalDateTime.now());

                    alarmDataDTOList.add(alarmDataDTO);

                    // 转换为ES实体
                    DeviceAlarmDataES esItem = new DeviceAlarmDataES();
                    // 复制相同字段（字段名一致时直接拷贝）
                    BeanUtils.copyProperties(alarmDataDTO, esItem);

                    esList.add(esItem);
                }
            }
        }

        if(!esList.isEmpty()) {
            esAsyncService.asyncSaveBatch(esList, devId, String.valueOf(txnNo));
            log.info("ES异步保存任务已提交，数据量: {}，设备ID: {}，交易号: {}",
                    esList.size(), devId, txnNo);
        }

        deviceAlarmDataService.saveBatch(alarmDataDTOList);

        return Result.success(msgType, devId, txnNo);
    }


}


