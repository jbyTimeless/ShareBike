package com.xyy.ebike.management.app;


import com.baomidou.mybatisplus.extension.service.IService;
import com.xyy.ebike.management.api.dataobject.DeviceAlarmDataDO;

import java.time.LocalDateTime;

public interface IDeviceAlarmDataService extends IService<DeviceAlarmDataDO> {
    void insert(DeviceAlarmDataDO alarmDataDTO);


    int deleteExpiredData(LocalDateTime cleanTimePoint);

}
