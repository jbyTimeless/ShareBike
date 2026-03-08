package com.xyy.ebike.management.app;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyy.ebike.management.api.dataobject.DeviceBatterySwapCabinetDO;

import java.util.Map;

public interface IDeviceBatterySwapCabinetService extends IService<DeviceBatterySwapCabinetDO> {
    void batchUpdateAttributes(String devId, Map<String, Object> updateFields);

    void saveOrUpdateByDevId(DeviceBatterySwapCabinetDO cabinetDO);

    void updateByDevId(DeviceBatterySwapCabinetDO cabinetDO);

}
