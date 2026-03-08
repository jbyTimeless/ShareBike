package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.ClientUserRepairDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 报修配置表 Mapper 接口
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-28
 */
@Mapper
public interface ClientUserRepairMapper extends BaseMapper<ClientUserRepairDO> {

}
