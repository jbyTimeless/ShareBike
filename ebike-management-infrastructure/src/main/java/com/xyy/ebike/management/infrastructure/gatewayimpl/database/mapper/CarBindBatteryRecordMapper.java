package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.xyy.ebike.management.infrastructure.config.mybatisplus.mapper.MyBaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarBindBatteryRecordDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Description 配件批次信息mapper
 * @Author 余孛
 * @Date 2022/5/5 14:43
 */
@Mapper
public interface CarBindBatteryRecordMapper extends MyBaseMapper<CarBindBatteryRecordDO> {
}
