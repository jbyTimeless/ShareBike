package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.domain.entity.InterfacePermissionEntity;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.MenuDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Collection;
import java.util.List;

/**
 * <p>
 * 菜单表 Mapper 接口
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-03
 */
@Mapper
public interface MenuMapper extends BaseMapper<MenuDO> {

    @Select("select distinct perms from t_management_menu m " +
            "left join t_management_menu_role mr on mr.iz_del = 0 and mr.menu_id = m.id " +
            "left join t_management_user ur on ur.iz_del = 0 and mr.role_id = ur.role_id " +
            "where m.iz_del = 0 and type <> 4 and ur.id = #{userId}")
    Collection<String> selectMenuPermsByUserId(@Param("userId") Long userId);

    @InterceptorIgnore(tenantLine = "true")
    List<InterfacePermissionEntity> selectInterfacePermission();
}
