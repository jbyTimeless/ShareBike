package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.UserDeviceRecordDO;
import com.xyy.ebike.management.domain.entity.UserDeviceRecordEntity;
import com.xyy.ebike.management.domain.gateway.UserDeviceRecordGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.UserDeviceRecordMapper;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName UserDeviceRecordGatewayImpl.java
 * @Description
 * @createTime 2021年11月05日 10:20:00
 */
@Service
public class UserDeviceRecordGatewayImpl implements UserDeviceRecordGateway {

    @Resource
    private UserDeviceRecordMapper userDeviceRecordMapper;

    @JProfiler
    @Override
    public UserDeviceRecordEntity select(Long id) {
        return ConvertorHelper.copyProperties(userDeviceRecordMapper.selectById(id), UserDeviceRecordEntity.class);
    }

    @JProfiler
    @Override
    public Boolean add(UserDeviceRecordEntity userDeviceRecordEntity) {
        userDeviceRecordMapper.insert(ConvertorHelper.copyProperties(userDeviceRecordEntity, UserDeviceRecordDO.class));
        return true;
    }

    @JProfiler
    @Override
    public UserDeviceRecordEntity select(UserDeviceRecordEntity userDeviceRecordEntity) {
        LambdaQueryWrapper<UserDeviceRecordDO> wrapper = new LambdaQueryWrapper<UserDeviceRecordDO>()
                .eq(UserDeviceRecordDO::getUserId, userDeviceRecordEntity.getUserId())
                .eq(UserDeviceRecordDO::getType, userDeviceRecordEntity.getType())
                .eq(UserDeviceRecordDO::getCode, userDeviceRecordEntity.getCode())
                .eq(UserDeviceRecordDO::getName, userDeviceRecordEntity.getName())
                .eq(UserDeviceRecordDO::getLoginResult, 0)
                .orderBy(true, false, UserDeviceRecordDO::getId)
                .last("limit 1");
        return ConvertorHelper.copyProperties(userDeviceRecordMapper.selectOne(wrapper), UserDeviceRecordEntity.class);
    }
}
