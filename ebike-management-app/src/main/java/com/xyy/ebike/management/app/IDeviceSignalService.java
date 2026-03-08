package com.xyy.ebike.management.app;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyy.ebike.management.api.dataobject.DeviceSignalMapDO;

public interface IDeviceSignalService extends IService<DeviceSignalMapDO> {

    DeviceSignalMapDO selectBySignalId(String signalId);

    String selectFieldBySignalId(String signalId);
}
