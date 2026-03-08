package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.MsgRecordDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 消息流水表 Mapper 接口
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-27
 */
@Mapper
public interface MsgRecordMapper extends BaseMapper<MsgRecordDO> {

}
