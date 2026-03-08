package com.xyy.ebike.management.app.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyy.ebike.management.api.dataobject.DeviceBaseInfoDO;
import com.xyy.ebike.management.app.IDeviceBaseInfoService;
import com.xyy.ebike.management.app.mapper.DeviceBaseInfoMapper;
import com.xyy.ebike.management.common.constant.DeviceRedisKey;
import com.xyy.ebike.management.common.constant.DeviceTypeContent;
import com.xyy.redis.RedisMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class DeviceBaseInfoServiceImpl extends ServiceImpl<DeviceBaseInfoMapper, DeviceBaseInfoDO> implements IDeviceBaseInfoService {

    private final DeviceBaseInfoMapper deviceBaseInfoMapper;

    private final RedisMapper redisMapper;
    @Override
    public DeviceBaseInfoDO selectByDevId(String devId) {
        QueryWrapper<DeviceBaseInfoDO> wrapper = new QueryWrapper<>();
        wrapper.eq("dev_id", devId);
        return deviceBaseInfoMapper.selectOne(wrapper);
    }

    @Override
    public Integer selectDevTypeByDevId(String devId) {


        String key = DeviceRedisKey.DEVICE_TYPE.format(devId);
        String typeValue = redisMapper.get(key);
        Integer devType = null;
        if (typeValue != null) {
            devType = Optional.of(typeValue).map(Integer::valueOf).orElse(null);
            return devType;
        }

        QueryWrapper<DeviceBaseInfoDO> wrapper = new QueryWrapper<>();
        wrapper.select("dev_type")  // 新增字段选择
                .eq("dev_id", devId);
        DeviceBaseInfoDO deviceBaseInfoDO = deviceBaseInfoMapper.selectOne(wrapper);
        if(deviceBaseInfoDO == null){
            return null;
        }
        Integer type = deviceBaseInfoDO.getDevType();
        asyncUpdateCache(key, type);
        return type;
    }

    /**
     * 异步更新缓存
     */
    @Async
    protected void asyncUpdateCache(String key, Integer devType) {
        try {
            if (devType != null) {
                redisMapper.set(key, String.valueOf(devType), DeviceRedisKey.DEVICE_TYPE.getTimeout(), TimeUnit.MINUTES);
            }
        } catch (Exception ignored) {
        }
    }
    @Override
    public void insert(DeviceBaseInfoDO deviceBaseInfoDO) {
        deviceBaseInfoMapper.insert(deviceBaseInfoDO);
    }
}
