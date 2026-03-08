package com.xyy.ebike.management.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import com.xyy.ebike.management.api.dataobject.DeviceSignalMapDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface DeviceSignalMapper extends BaseMapper<DeviceSignalMapDO> {
    @Select("SELECT field FROM ebike_management.t_management_device_signal_mapper WHERE signal_id = #{signalId} LIMIT 1")
    String selectFieldBySignalId(String signalId);
}
