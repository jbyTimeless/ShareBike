package com.xyy.ebike.management.app.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyy.ebike.management.api.dataobject.DeviceBatterySwapCabinetDO;
import com.xyy.ebike.management.api.dataobject.DeviceBatterySwapCabinetDoorDO;
import com.xyy.ebike.management.app.IDeviceBatterySwapCabinetDoorService;
import com.xyy.ebike.management.app.mapper.DeviceBatterySwapCabinetDoorMapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author JIA BOYAN
 * date 2025/07/16
 * @Description TODO
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class DeviceBatterySwapCabinetDoorServiceImpl extends ServiceImpl<DeviceBatterySwapCabinetDoorMapper, DeviceBatterySwapCabinetDoorDO> implements IDeviceBatterySwapCabinetDoorService {

    private final DeviceBatterySwapCabinetDoorMapper deviceBatterySwapCabinetDoorMapper;

    @Override
    public void batchInsertOrUpdate(List<DeviceBatterySwapCabinetDoorDO> doorList) {
        if (CollectionUtils.isEmpty(doorList)) {
            return;
        }
        String devId = doorList.get(0).getDevId();
        if(devId == null || devId.isEmpty()) {
            return;
        }

        deviceBatterySwapCabinetDoorMapper.delete(new LambdaQueryWrapper<DeviceBatterySwapCabinetDoorDO>().eq(DeviceBatterySwapCabinetDoorDO::getDevId, devId));

        deviceBatterySwapCabinetDoorMapper.batchInsertOrUpdate(doorList);
    }


    @Override
    public List<DeviceBatterySwapCabinetDoorDO> getByDevId(String devId) {
        return deviceBatterySwapCabinetDoorMapper.selectList(new QueryWrapper<DeviceBatterySwapCabinetDoorDO>().eq("dev_id", devId));
    }

    @Override
    public List<DeviceBatterySwapCabinetDoorDO> getByDevIds(List<String> devIds) {
        return deviceBatterySwapCabinetDoorMapper.selectByDevIds(devIds);
    }


}
