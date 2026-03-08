package com.xyy.ebike.management.app;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyy.ebike.management.api.dataobject.DeviceBatterySwapCabinetDO;
import com.xyy.ebike.management.api.dataobject.DeviceBatterySwapCabinetDoorDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author JIA BOYAN
 * date 2025/07/16
 * @Description TODO
 */
public interface IDeviceBatterySwapCabinetDoorService extends IService<DeviceBatterySwapCabinetDoorDO> {

    void batchInsertOrUpdate(List<DeviceBatterySwapCabinetDoorDO> doorList);

    List<DeviceBatterySwapCabinetDoorDO> getByDevId(String devId);

    List<DeviceBatterySwapCabinetDoorDO> getByDevIds(List<String> devIds);

}
