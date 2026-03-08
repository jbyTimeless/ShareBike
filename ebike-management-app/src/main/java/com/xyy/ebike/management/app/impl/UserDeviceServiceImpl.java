package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.clientobject.UserDeviceCO;
import com.xyy.ebike.management.api.dto.UserDeviceAuthorizeCmd;
import com.xyy.ebike.management.api.dto.UserDeviceCmd;
import com.xyy.ebike.management.app.UserDeviceService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.enums.BoolEnum;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.UserDeviceEntity;
import com.xyy.ebike.management.domain.entity.UserDeviceRecordEntity;
import com.xyy.ebike.management.domain.gateway.UserDeviceGateway;
import com.xyy.ebike.management.domain.gateway.UserDeviceRecordGateway;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName UserDeviceServiceImpl.java
 * @Description
 * @createTime 2021年11月05日 10:07:00
 */
@Service
public class UserDeviceServiceImpl implements UserDeviceService {
    @Resource
    private UserDeviceGateway userDeviceGateway;
    @Resource
    private UserDeviceRecordGateway userDeviceRecordGateway;

    @JProfiler
    @Override
    public List<UserDeviceCO> getByUserId(Long userId) {
        return ConvertorHelper.convert(userDeviceGateway.getByUserId(userId), UserDeviceCO.class);
    }

    @JProfiler
    @Override
    public Integer authorize(UserDeviceAuthorizeCmd cmd) {
        UserDeviceRecordEntity userDeviceRecordEntity = userDeviceRecordGateway.select(cmd.getId());
        if (userDeviceRecordEntity == null) {
            throw new BizException(ManagementMsgCode.USER_DEVICE_RECORD_NOT_EXIST);
        }
        // 判断是否已经授权了
        if (StringUtils.isNotNull(userDeviceGateway.getByCode(userDeviceRecordEntity.getCode()))) {
            return 1;
        }
        UserDeviceEntity entity = new UserDeviceEntity();
        entity.setCode(userDeviceRecordEntity.getCode());
        entity.setName(userDeviceRecordEntity.getName());
        entity.setType(userDeviceRecordEntity.getType());
        entity.setUserId(userDeviceRecordEntity.getUserId());
        entity.setStatus(Boolean.valueOf(BoolEnum.TRUE.getCode().toString()));
        return userDeviceGateway.authorize(entity);
    }

    @JProfiler
    @Override
    public Integer update(UserDeviceCmd cmd) {
        return userDeviceGateway.update(ConvertorHelper.copyProperties(cmd, UserDeviceEntity.class));
    }
}
