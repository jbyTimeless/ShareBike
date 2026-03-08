package com.xyy.ebike.management.app.impl;

import com.xyy.ebike.management.api.dto.DeviceCmd;
import com.xyy.ebike.management.app.DeviceService;
import com.xyy.ebike.management.domain.entity.DeviceEntity;
import com.xyy.ebike.management.domain.gateway.DeviceGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author wxd
 * @date 2021-11-18 15:00
 */
@Service
public class DeviceServiceImpl implements DeviceService {

    @Resource
    private DeviceGateway deviceGateway;

    @JProfiler
    @Override
    public Boolean saveOrUpdate(DeviceCmd cmd) {
        DeviceEntity deviceEntity = new DeviceEntity();
        deviceEntity.setImei(cmd.getImei());
        deviceEntity.setImsi(cmd.getImsi());
        deviceEntity.setDVersion(cmd.getVersion());
        deviceEntity.setType(cmd.getDeviceType());
        return deviceGateway.saveOrUpdate(deviceEntity);
    }

    @JProfiler
    @Override
    public Boolean saveOrUpdate(List<DeviceCmd> cmdList){
        List<DeviceEntity> collect = cmdList.stream().map(cmd -> {
            DeviceEntity deviceEntity = new DeviceEntity();
            deviceEntity.setImei(cmd.getImei());
            deviceEntity.setImsi(cmd.getImsi());
            deviceEntity.setDVersion(cmd.getVersion());
            deviceEntity.setType(cmd.getDeviceType());
            deviceEntity.setTenantId(cmd.getCommandContext().getTenantId());
            deviceEntity.setCreatedPin(cmd.getCommandContext().getPin());
            deviceEntity.setUpdatedPin(cmd.getCommandContext().getPin());
            return deviceEntity;
        }).collect(Collectors.toList());
        return deviceGateway.saveOrUpdateBatch(collect);
    }
}
