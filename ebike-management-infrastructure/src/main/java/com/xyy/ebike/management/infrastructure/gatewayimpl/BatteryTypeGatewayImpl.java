package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.constant.ManagementRedisKey;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.BatteryTypeDO;
import com.xyy.ebike.management.domain.entity.BatteryTypeEntity;
import com.xyy.ebike.management.domain.gateway.BatteryTypeGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.BatteryTypeMapper;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.redis.RedisMapper;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 电池型号
 *
 * @author wxd
 * @date 2021-10-27 14:21
 */
@Service
public class BatteryTypeGatewayImpl implements BatteryTypeGateway {

    @Autowired
    private BatteryTypeMapper batteryTypeMapper;

    @Autowired
    private RedisMapper redisMapper;

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.BATTERY_ADD)
    public Integer add(BatteryTypeEntity batteryTypeEntity) {
        BatteryTypeDO batteryTypeDO = batteryTypeMapper.selectOne(new LambdaQueryWrapper<BatteryTypeDO>()
                .eq(BatteryTypeDO::getName,batteryTypeEntity.getName()));
        if (StringUtils.isNotNull(batteryTypeDO)){
            throw new BizException(ManagementMsgCode.BATTERY_NAME_NOT_UNIQUE);
        }

        int count = batteryTypeMapper.insert(ConvertorHelper.copyProperties(batteryTypeEntity, BatteryTypeDO.class));
        // 将电压电池映射关系存入redis缓存
        if (count > 0){
            String redisKey = ManagementRedisKey.NEW_BATTERY_MODEL.format(CommandContextHolder.getTenantId(),batteryTypeEntity.getName());
            redisMapper.set(redisKey,batteryTypeEntity.getVoltageMapElectricity());
        }
        return count;
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.BATTERY_LIST)
    public List<BatteryTypeEntity> getBatteryTypeList() {
        List<BatteryTypeDO> doList = batteryTypeMapper.selectList(null);
        return ConvertorHelper.convert(doList,BatteryTypeEntity.class);
    }
}
