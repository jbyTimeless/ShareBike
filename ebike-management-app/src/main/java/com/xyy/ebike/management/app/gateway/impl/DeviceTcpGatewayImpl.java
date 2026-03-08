package com.xyy.ebike.management.app.gateway.impl;


import com.xyy.ebike.management.api.co.CabResult;
import com.xyy.ebike.management.api.entity.Result;
import com.xyy.ebike.management.app.BatterySwapCabinetService;
import com.xyy.ebike.management.app.BatteryTcpService;

import com.xyy.ebike.management.app.IBatterySwapCabinetRemoteResultService;
import com.xyy.ebike.management.app.gateway.DeviceTcpGateway;
import com.xyy.ebike.management.common.constant.DeviceTcpMsgContent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;

@Component
@Slf4j
public class DeviceTcpGatewayImpl implements DeviceTcpGateway {

    @Autowired
    private BatteryTcpService batteryTcpService ;

    @Autowired
    private BatterySwapCabinetService batterySwapCabinetService;

    @Autowired
    private IBatterySwapCabinetRemoteResultService batterySwapCabinetRemoteResultService;

    @Override
    public Result selectBatteryMegType(Map<String, Object> messageMap) {

        Integer msgType = (Integer) messageMap.get("msgType");

        if (msgType == null) {
            return Result.error("msgType不能为空");
        }

        if(msgType.equals(DeviceTcpMsgContent.LOGIN)){
            return batteryTcpService.login(messageMap);
        }else if(msgType.equals(DeviceTcpMsgContent.ATTRIBUTE_ESCALATION)){
            return batteryTcpService.attributeEscalation(messageMap);
        }else if(msgType.equals(DeviceTcpMsgContent.ALARM_REPORTING)){
            return batteryTcpService.alarmReporting(messageMap);
        }else{
            return Result.error("接口错误");
        }
    }

    @Override
    public CabResult selectBatterySwapCabinet(Map<String, Object> messageMap) {
        Integer msgType = (Integer) messageMap.get("msgType");

        if (msgType == null) {
            return CabResult.error("msgType不能为空");
        }

        if (msgType.equals(DeviceTcpMsgContent.LOGIN)) {
            return batterySwapCabinetService.login(messageMap);
        } else if (msgType.equals(DeviceTcpMsgContent.ATTRIBUTE_ESCALATION) ||
                msgType.equals(DeviceTcpMsgContent.BACKUP_ATTRIBUTE_ESCALATION)) {
            return batterySwapCabinetService.attributeEscalation(messageMap);
        } else if (msgType.equals(DeviceTcpMsgContent.CAB_ALARM_REPORTING)) {
            return batterySwapCabinetService.alarmReporting(messageMap);
        } else if (msgType.equals(DeviceTcpMsgContent.CAB_REMOTE_CONTROL)) {
            batterySwapCabinetRemoteResultService.asyncDeliverRemoteResult(messageMap);
            return batterySwapCabinetService.remoteControlReturn(messageMap);
        } else if (msgType.equals(DeviceTcpMsgContent.CAB_COMMON_RETURN)) {
            batterySwapCabinetService.commonReturn(messageMap);
            return null;
        } else if (msgType.equals(DeviceTcpMsgContent.BACKUP_HEARTBEAT)) {
            return batterySwapCabinetService.handleBackupHeartbeat(messageMap);
        } else {
            return CabResult.error("接口错误");
        }
    }


}
