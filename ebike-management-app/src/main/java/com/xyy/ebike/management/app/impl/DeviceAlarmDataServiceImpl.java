package com.xyy.ebike.management.app.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyy.ebike.management.api.dataobject.DeviceAlarmDataDO;
import com.xyy.ebike.management.app.IDeviceAlarmDataService;
import com.xyy.ebike.management.app.mapper.DeviceAlarmDataMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class DeviceAlarmDataServiceImpl extends ServiceImpl<DeviceAlarmDataMapper, DeviceAlarmDataDO> implements IDeviceAlarmDataService {

    private final DeviceAlarmDataMapper deviceAlarmDataMapper;


    @Override
    public void insert(DeviceAlarmDataDO alarmDataDTO) {
        deviceAlarmDataMapper.insert(alarmDataDTO);
    }

    @Override
    public int deleteExpiredData(LocalDateTime cleanTimePoint) {
        LambdaQueryWrapper<DeviceAlarmDataDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.le(DeviceAlarmDataDO::getCreateTime, cleanTimePoint);
        return deviceAlarmDataMapper.delete(queryWrapper);
    }
}
