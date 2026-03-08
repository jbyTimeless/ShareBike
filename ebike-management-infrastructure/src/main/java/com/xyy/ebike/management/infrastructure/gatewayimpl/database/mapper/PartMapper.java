package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.PartDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Description
 * @Date 2021/12/20
 * @Created HTZ
 */
@Mapper
public interface PartMapper extends BaseMapper<PartDO> {
}
