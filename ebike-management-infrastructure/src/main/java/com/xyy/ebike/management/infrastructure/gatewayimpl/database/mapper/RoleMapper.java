package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.RoleDO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 角色表 Mapper 接口
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
@Mapper
public interface RoleMapper extends BaseMapper<RoleDO> {

    @Insert({"<script> INSERT INTO `t_management_role` (`id`, `tenant_id`, `name`, `role`, `sort`, `status`, `remark`, `created_at`, `created_pin`, `updated_at`, `updated_pin`) " +
            "VALUES " +
            "(#{role.id}, #{role.tenantId}, #{role.name}, #{role.role}, #{role.sort}, #{role.status}, #{role.remark}, #{role.createdAt}, #{role.createdPin}, #{role.updatedAt}, #{role.updatedPin})" +
            "</script>"})
    @InterceptorIgnore(tenantLine = "true")
    Integer insertRole(@Param("role") RoleDO role);
}
