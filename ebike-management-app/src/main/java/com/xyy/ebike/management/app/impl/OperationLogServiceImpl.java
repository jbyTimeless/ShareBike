package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.clientobject.CarSwitchLockLogCo;
import com.xyy.ebike.management.api.clientobject.LogItemCo;
import com.xyy.ebike.management.api.clientobject.OperationLogCo;
import com.xyy.ebike.management.api.dto.LogItemCmd;
import com.xyy.ebike.management.api.dto.OperationLogCmd;
import com.xyy.ebike.management.app.OperationLogService;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.ClientUserEntity;
import com.xyy.ebike.management.domain.entity.OperationLogEntity;
import com.xyy.ebike.management.domain.entity.SlsLogQueryEntity;
import com.xyy.ebike.management.domain.entity.UserEntity;
import com.xyy.ebike.management.domain.gateway.ClientUserGateway;
import com.xyy.ebike.management.domain.gateway.OperationLogGateway;
import com.xyy.ebike.management.domain.gateway.UserGateway;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author wxd
 * @date 2021-11-30 11:24
 */
@Service
@Slf4j
public class OperationLogServiceImpl implements OperationLogService {

    @Resource
    private OperationLogGateway operationLogGateway;

    @Resource
    private UserGateway userGateway;

    @Resource
    private ClientUserGateway clientUserGateway;

    @JProfiler
    @Override
    public List<OperationLogCo> page(OperationLogCmd cmd) {
        SlsLogQueryEntity query = ConvertorHelper.copyProperties(cmd, SlsLogQueryEntity.class);
        OperationLogEntity entity = ConvertorHelper.copyProperties(cmd, OperationLogEntity.class);
        entity.setEventType(cmd.getType());
        entity.setTenantId(CommandContextHolder.getCommandContext().getTenantId());
        entity.setPhone(null);
        if (StringUtils.isNotEmpty(cmd.getPhone())) {
            List<String> pins = new ArrayList<>();
            // B端用户
            UserEntity user = userGateway.getUser(cmd.getPhone());
            if (user != null) {
                pins.add(user.getPin());
            }
            // C端用户
            ClientUserEntity clientUser = null;
            try {
                clientUser = clientUserGateway.getByPhone(cmd.getPhone());
            } catch (Throwable a) {
                log.warn("get client user error", a);
            }
            if (clientUser != null) {
                pins.add(clientUser.getPin());
            }
            if (StringUtils.isEmpty(pins)) {
                pins.add(cmd.getPhone());
            }
            entity.setPins(pins);
        }
        entity.setPlatform("");
        // 对eventType做处理，传入数据为ID
        if (StringUtils.isNotEmpty(entity.getEventType())) {
            String[] ids = entity.getEventType().split(",");
            switch (ids.length) {
                case 1:
                    String eventType = operationLogGateway.getEventType(Long.parseLong(ids[0])).stream().collect(Collectors.joining(","));
                    if (StringUtils.isNotEmpty(eventType)) {
                        entity.setEventType(eventType);
                    }
                    break;
                case 2:
                    entity.setEventType(operationLogGateway.getEventType(Long.parseLong(ids[1])).stream().collect(Collectors.joining(",")));
                    break;
                case 3:
                    entity.setEventType(operationLogGateway.getEventType(Long.parseLong(ids[2])).stream().collect(Collectors.joining(",")));
                    break;
                case 4:
                    entity.setEventType(operationLogGateway.getEventType(Long.parseLong(ids[3])).stream().collect(Collectors.joining(",")));
                    break;
                default:
                    break;
            }
            if ("1".equals(ids[0]) || "5".equals(ids[0])) {
                entity.setPlatform("pc");
            } else if ("2".equals(ids[0])) {
                entity.setPlatform("ios,android");
            } else if ("3".equals(ids[0])) {
                entity.setPlatform("wechat");
            }
        }

        query.setOperationLogEntity(entity);
        List<OperationLogEntity> list = operationLogGateway.page(query);
        if (list.isEmpty()) {
            return null;
        }
        List<String> clientUserPins = list.stream().filter(log -> log.getPin() != null && log.getPin().startsWith("a_")).map(OperationLogEntity::getPin).collect(Collectors.toList());
        List<UserEntity> users = new ArrayList<>();
        if (StringUtils.isNotEmpty(clientUserPins)) {
            List<ClientUserEntity> clientUserList = clientUserGateway.getByPins(clientUserPins);
            if (StringUtils.isNotEmpty(clientUserList)) {
                clientUserList.forEach(client -> {
                    users.add(new UserEntity().setPin(client.getPin()).setName(client.getAuthName()).setPhone(client.getPhone()));
                });
            }

        }
        String[] busUsers = list.stream().filter(log -> log.getPin() != null && log.getPin().startsWith("b_")).map(OperationLogEntity::getPin).toArray(String[]::new);
        if (StringUtils.isNotEmpty(busUsers)) {
            users.addAll(userGateway.getUserListByPin(busUsers));
        }
        list.forEach(logEntity -> {
            List<UserEntity> collect = users.stream().filter(item -> item.getPin().equals(logEntity.getPin())).collect(Collectors.toList());
            if (!collect.isEmpty()) {
                UserEntity user = collect.get(0);
                logEntity.setName(user.getName());
                logEntity.setPhone(user.getPhone());
            }
        });
        return ConvertorHelper.convert(list, OperationLogCo.class);
    }

    @Override
    public List<LogItemCo> eventTree(LogItemCmd cmd) {
        return ConvertorHelper.convert(operationLogGateway.eventTree(cmd.getType()), LogItemCo.class);
    }

    @Override
    public List<CarSwitchLockLogCo> carSwitchLockLog(OperationLogCmd cmd) {
        SlsLogQueryEntity query = ConvertorHelper.copyProperties(cmd, SlsLogQueryEntity.class);
        OperationLogEntity operationLogEntity = ConvertorHelper.copyProperties(cmd, OperationLogEntity.class);
        query.carSwitchLockLogQry(operationLogEntity);
        List<OperationLogEntity> list = operationLogGateway.page(query);
        list.sort((v1,v2) -> v2.getTime().compareTo(v1.getTime()));
        String[] busUsers = list.stream().filter(log -> log.getPin() != null && log.getPin().startsWith("b_")).map(OperationLogEntity::getPin).toArray(String[]::new);
        List<UserEntity> users = new ArrayList<>();
        if (StringUtils.isNotEmpty(busUsers)) {
            users.addAll(userGateway.getUserListByPin(busUsers));
        }
        list.forEach(logEntity -> {
            List<UserEntity> collect = users.stream().filter(item -> item.getPin().equals(logEntity.getPin())).collect(Collectors.toList());
            if (!collect.isEmpty()) {
                UserEntity user = collect.get(0);
                logEntity.setName(user.getName());
                logEntity.setPhone(user.getPhone());
            }
        });

        return ConvertorHelper.convert(list,CarSwitchLockLogCo.class);
    }

}
