package com.xyy.ebike.management.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.api.dataobject.DeviceBatteryCellVoltageDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


@Mapper
public interface DeviceBatteryCellVoltageMapper extends BaseMapper<DeviceBatteryCellVoltageDO> {
    void batchUpdate(List<DeviceBatteryCellVoltageDO> cellVoltageList);

}
