package com.xyy.ebike.management.app;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyy.ebike.management.api.dataobject.DeviceBatteryDO;

import java.util.Map;


public interface IDeviceBatteryService extends IService<DeviceBatteryDO> {
    void updateBatteryAttribute(String devId,String field, Object convertedValue);

    void insert(DeviceBatteryDO deviceBatteryDO);

    void batchUpdateAttributes(String devId, Map<String, Object> updateFields);

}
