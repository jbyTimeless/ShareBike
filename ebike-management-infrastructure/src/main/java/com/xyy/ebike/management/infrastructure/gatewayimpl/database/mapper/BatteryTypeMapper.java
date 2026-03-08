package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.BatteryTypeDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 电池型号Mapper
 *
 * @author wxd
 * @date 2021-10-26 17:36
 */
@Mapper
public interface BatteryTypeMapper extends BaseMapper<BatteryTypeDO> {
}
