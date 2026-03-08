package com.xyy.ebike.management.app;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyy.ebike.management.api.dataobject.DeviceBatteryCellVoltageDO;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface IDeviceBatteryCellVoltageService extends IService<DeviceBatteryCellVoltageDO> {
    void saveBatchByMap(String devId, Map<String, Object> cellStorage, Long txnNo);

    void deleteAllCellByDevId(String devId);

    boolean selectByDevId(String devId);

    List<DeviceBatteryCellVoltageDO> selectCellByDevId(String devId);

    void saveIfNotExist(String devId, Set<String> cellNames);

    void saveCellVoltage(String devId, Map<String, Object> cellStorage, Long txnNo);
}
