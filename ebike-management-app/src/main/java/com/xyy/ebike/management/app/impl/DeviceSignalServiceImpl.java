package com.xyy.ebike.management.app.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyy.ebike.management.api.dataobject.DeviceSignalMapDO;
import com.xyy.ebike.management.app.IDeviceSignalService;
import com.xyy.ebike.management.app.mapper.DeviceSignalMapper;
import com.xyy.ebike.management.common.constant.DeviceRedisKey;
import com.xyy.redis.RedisMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * @author JIA BOYAN
 * @date 2025/8/4
 */
@Service
@RequiredArgsConstructor
public class DeviceSignalServiceImpl extends ServiceImpl<DeviceSignalMapper, DeviceSignalMapDO> implements IDeviceSignalService {

    private final DeviceSignalMapper deviceSignalMapper;

    private final RedisMapper redisMapper;

    @Override
    public DeviceSignalMapDO selectBySignalId(String signalId) {
        if (signalId == null || signalId.isEmpty()) {
            return null;
        }

        // 1. 构建Redis缓存键，包含signalId作为唯一标识
        String redisKey = DeviceRedisKey.BATTERY_SIGNAL_MAPPER.format(signalId);

        // 2. 先查询Redis缓存
        String jsonValue = redisMapper.get(redisKey);
        if (jsonValue != null) {
            // 缓存命中，将JSON字符串反序列化为对象并返回
            return JSON.parseObject(jsonValue, DeviceSignalMapDO.class);
        }

        // 3. 缓存未命中，查询数据库
        LambdaQueryWrapper<DeviceSignalMapDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(DeviceSignalMapDO::getSignalId, signalId)
                .last("LIMIT 1");

        DeviceSignalMapDO result = deviceSignalMapper.selectOne(queryWrapper);

        // 4. 将数据库查询结果写入Redis缓存（如果结果不为空）
        if (result != null) {
            // 将对象序列化为JSON字符串存储
            String jsonResult = JSON.toJSONString(result);
            redisMapper.set(redisKey, jsonResult,
                    DeviceRedisKey.BATTERY_SIGNAL_MAPPER.getTimeout(), TimeUnit.SECONDS);
        }

        return result;
    }

    @Override
    public String selectFieldBySignalId(String signalId) {
        if (signalId == null || signalId.isEmpty()) {
            return null;
        }

        // 1. 构建Redis缓存键
        String redisKey = DeviceRedisKey.BATTERY_SIGNAL_FIELD.format(signalId);

        // 2. 先查询Redis缓存
        String fieldValue = redisMapper.get(redisKey);
        if (fieldValue != null) {
            // 缓存命中，直接返回字段值
            return fieldValue;
        }


        String field = deviceSignalMapper.selectFieldBySignalId(signalId);
        // 4. 将数据库查询结果写入Redis缓存（如果结果不为空）
        if (field != null) {
            redisMapper.set(redisKey, field,
                    DeviceRedisKey.BATTERY_SIGNAL_FIELD.getTimeout(), TimeUnit.SECONDS);
        }

        return field;
    }

}
