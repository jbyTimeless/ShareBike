package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.UserMenuDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author wxd
 * @date 2022-02-21 10:18
 */

@Mapper
public interface UserMenuMapper extends BaseMapper<UserMenuDO> {
}
