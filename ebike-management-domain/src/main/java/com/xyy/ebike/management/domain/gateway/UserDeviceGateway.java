package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.UserDeviceEntity;

import java.util.List;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName UserDeviceGateway.java
 * @Description
 * @createTime 2021年11月05日 10:08:00
 */
public interface UserDeviceGateway {
    List<UserDeviceEntity> getByUserId(Long userId);

    Integer authorize(UserDeviceEntity entity);

    Integer update(UserDeviceEntity entity);

    UserDeviceEntity getByCode(String code);

    /**
     * 判断设备是否授权
     *
     * @param userDeviceEntity 入参
     * @return
     */
    boolean select(UserDeviceEntity userDeviceEntity);
}
