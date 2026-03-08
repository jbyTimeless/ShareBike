package com.xyy.ebike.management.app.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyy.ebike.management.api.dataobject.DeviceBatteryDO;
import com.xyy.ebike.management.app.IDeviceBatteryService;

import com.xyy.ebike.management.app.mapper.DeviceBatteryMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class DeviceBatteryServiceImpl extends ServiceImpl<DeviceBatteryMapper, DeviceBatteryDO> implements IDeviceBatteryService {

    private final DeviceBatteryMapper deviceBatteryMapper;
    @Override
    public void updateBatteryAttribute(String devId, String filed,Object convertedValue) {

        deviceBatteryMapper.updateBatteryAttribute(devId, filed,convertedValue);
    }

    @Override
    public void insert(DeviceBatteryDO deviceBatteryDO) {
        deviceBatteryMapper.insert(deviceBatteryDO);
    }

    @Override
    public void batchUpdateAttributes(String devId, Map<String, Object> fields) {
        // 使用 UpdateWrapper 直接构建 SET 子句
        UpdateWrapper<DeviceBatteryDO> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("dev_id", devId);

        fields.forEach((fieldName, value) -> {
            updateWrapper.set(fieldName, value); // 直接使用字段名和值
        });

        // 执行空实体更新（实际根据 wrapper 生成 SQL）
        this.update(new DeviceBatteryDO(), updateWrapper);
    }
}
