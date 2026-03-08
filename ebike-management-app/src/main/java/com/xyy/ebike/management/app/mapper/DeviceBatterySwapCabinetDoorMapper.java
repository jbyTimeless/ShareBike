package com.xyy.ebike.management.app.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.api.dataobject.DeviceBatterySwapCabinetDoorDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * @author JIA BOYAN
 * date 2025/07/16
 * @Description TODO
 */
@Mapper
public interface DeviceBatterySwapCabinetDoorMapper extends BaseMapper<DeviceBatterySwapCabinetDoorDO> {

    void batchUpdate(List<DeviceBatterySwapCabinetDoorDO> doorList);

    void batchUpdateDoor(Map<String, Object> sqlParams);

    void batchInsertOrUpdate(List<DeviceBatterySwapCabinetDoorDO> doorList);

    void batchInsertOrUpdateAndDeleteMore(List<DeviceBatterySwapCabinetDoorDO> doorList);



    @Select("<script>" +
            "SELECT * FROM t_management_device_batteryswapcabinet_door " +
            "WHERE dev_id IN " +
            "<foreach collection='devIds' item='devId' open='(' separator=',' close=')'>" +
            "#{devId}" +
            "</foreach>" +
            "</script>")
    List<DeviceBatterySwapCabinetDoorDO> selectByDevIds(@Param("devIds") List<String> devIds);

}
