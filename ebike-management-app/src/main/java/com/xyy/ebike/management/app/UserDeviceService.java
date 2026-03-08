package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.UserDeviceCO;
import com.xyy.ebike.management.api.dto.UserDeviceAuthorizeCmd;
import com.xyy.ebike.management.api.dto.UserDeviceCmd;

import java.util.List;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName UserDeviceService.java
 * @Description
 * @createTime 2021年11月05日 10:07:00
 */
public interface UserDeviceService {
    List<UserDeviceCO> getByUserId(Long userId);

    Integer authorize(UserDeviceAuthorizeCmd cmd);

    Integer update(UserDeviceCmd cmd);
}
