package com.xyy.ebike.management.app.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyy.ebike.management.api.dataobject.DeviceBatterySwapCabinetDO;
import com.xyy.ebike.management.app.IDeviceBatterySwapCabinetService;
import com.xyy.ebike.management.app.mapper.DeviceBatterySwapCabinetMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;


/**
 * 换电柜数据传输服务
 * @author JIA BOYAN
 * @date 2025-7-15 14:02
 */
@RequiredArgsConstructor
@Service
public class DeviceBatterySwapCabinetServiceImpl extends ServiceImpl<DeviceBatterySwapCabinetMapper, DeviceBatterySwapCabinetDO> implements IDeviceBatterySwapCabinetService {

    private final DeviceBatterySwapCabinetMapper deviceBatterySwapStationMapper;

    @Override
    public void batchUpdateAttributes(String devId, Map<String, Object> updateFields) {
        // 使用 UpdateWrapper 直接构建 SET 子句
        UpdateWrapper<DeviceBatterySwapCabinetDO> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("dev_id", devId);

        updateFields.forEach((fieldName, value) -> {
            updateWrapper.set(fieldName, value); // 直接使用字段名和值
        });

        // 执行空实体更新（实际根据 wrapper 生成 SQL）
        this.update(new DeviceBatterySwapCabinetDO(), updateWrapper);
    }

    @Override
    public void saveOrUpdateByDevId(DeviceBatterySwapCabinetDO cabinetDO) {
        deviceBatterySwapStationMapper.saveOrUpdateByDevId(cabinetDO);
    }

    @Override
    public void updateByDevId(DeviceBatterySwapCabinetDO cabinetDO) {
        deviceBatterySwapStationMapper.updateByDevId(cabinetDO);
    }
}
