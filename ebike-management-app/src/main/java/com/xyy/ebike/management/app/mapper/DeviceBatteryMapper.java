package com.xyy.ebike.management.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import com.xyy.ebike.management.api.dataobject.DeviceBatteryDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * @Description
 * @author JIA BOYAN
 * date 2025/06/20
 */
@Mapper
public interface DeviceBatteryMapper extends BaseMapper<DeviceBatteryDO> {


    @Update("UPDATE ebike_management.t_management_device_battery_record SET ${field} = #{value} WHERE dev_id = #{devId}")
    void updateBatteryAttribute(
            @Param("devId") String devId,
            @Param("field") String field,
            @Param("value") Object value
    );

}
