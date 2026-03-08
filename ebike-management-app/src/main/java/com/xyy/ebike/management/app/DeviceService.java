package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.dto.DeviceCmd;

import java.util.List;

/**
 * @author wxd
 * @date 2021-11-18 15:00
 */
public interface DeviceService {
    Boolean saveOrUpdate(DeviceCmd cmd);

    Boolean saveOrUpdate(List<DeviceCmd> cmdList);
}
