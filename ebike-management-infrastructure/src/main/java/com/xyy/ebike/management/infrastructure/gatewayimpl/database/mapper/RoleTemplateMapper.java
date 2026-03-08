package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.RoleTemplateDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 角色模板表 Mapper 接口
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
@Mapper
public interface RoleTemplateMapper extends BaseMapper<RoleTemplateDO> {

}
