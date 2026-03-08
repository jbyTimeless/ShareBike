package com.xyy.ebike.management.app;


import com.baomidou.mybatisplus.extension.service.IService;
import com.xyy.ebike.management.api.dataobject.DeviceBaseInfoDO;

public interface IDeviceBaseInfoService extends IService<DeviceBaseInfoDO> {

    DeviceBaseInfoDO selectByDevId(String devId);

    Integer selectDevTypeByDevId(String devId);


    void insert(DeviceBaseInfoDO deviceBaseInfoDO);

}
