package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.enums.BoolEnum;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.UserDeviceDO;
import com.xyy.ebike.management.domain.entity.UserDeviceEntity;
import com.xyy.ebike.management.domain.gateway.UserDeviceGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.UserDeviceMapper;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName UserDeviceGatewayImpl.java
 * @Description
 * @createTime 2021年11月05日 10:08:00
 */
@Service
public class UserDeviceGatewayImpl implements UserDeviceGateway {
    @Resource
    private UserDeviceMapper userDeviceMapper;

    @JProfiler
    @Override
    public List<UserDeviceEntity> getByUserId(Long userId) {
        LambdaQueryWrapper<UserDeviceDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserDeviceDO::getUserId, userId).eq(UserDeviceDO::getStatus, BoolEnum.TRUE.getCode().toString());
        return ConvertorHelper.convert(userDeviceMapper.selectList(queryWrapper), UserDeviceEntity.class);
    }

    @JProfiler
    @Override
    public Integer authorize(UserDeviceEntity entity) {
        UserDeviceEntity oriEntity = getByCode(entity.getCode());
        if (oriEntity == null) {
            return userDeviceMapper.insert(ConvertorHelper.copyProperties(entity, UserDeviceDO.class));
        } else {
            oriEntity.setStatus(entity.getStatus());
            return update(entity);
        }
    }

    @JProfiler
    @Override
    public Integer update(UserDeviceEntity entity) {
        return userDeviceMapper.updateById(ConvertorHelper.copyProperties(entity, UserDeviceDO.class));
    }

    @JProfiler
    @Override
    public UserDeviceEntity getByCode(String code) {
        return ConvertorHelper.copyProperties(userDeviceMapper.selectOne(new LambdaQueryWrapper<UserDeviceDO>().eq(UserDeviceDO::getCode, code)), UserDeviceEntity.class);
    }

    @JProfiler
    @Override
    public boolean select(UserDeviceEntity userDeviceEntity) {
        LambdaQueryWrapper<UserDeviceDO> wrapper = new LambdaQueryWrapper<UserDeviceDO>()
                .eq(UserDeviceDO::getUserId, userDeviceEntity.getUserId())
                .eq(UserDeviceDO::getType, userDeviceEntity.getType())
                .eq(UserDeviceDO::getName, userDeviceEntity.getName())
                .eq(UserDeviceDO::getCode, userDeviceEntity.getCode());
        return StringUtils.isNotNull(userDeviceMapper.selectOne(wrapper));
    }
}
