package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.UserDeviceRecordEntity;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName UserDeviceRecordGateway.java
 * @Description
 * @createTime 2021年11月05日 10:20:00
 */
public interface UserDeviceRecordGateway {
    UserDeviceRecordEntity select(Long id);

    Boolean add(UserDeviceRecordEntity userDeviceRecordEntity);

    /**
     * 查询登录日志
     *
     * @param userDeviceRecordEntity 条件
     * @return 结果
     */
    UserDeviceRecordEntity select(UserDeviceRecordEntity userDeviceRecordEntity);
}
