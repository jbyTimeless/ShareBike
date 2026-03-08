package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.domain.entity.UserEntity;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.PhoneTenantDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.RoleCountDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.TenantCountDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.UserDO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 用户信息表 Mapper 接口
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
public interface UserMapper extends BaseMapper<UserDO> {

    @Select("select * from t_management_user where phone = #{phone} and iz_del = 1 limit 1")
    UserDO getLogicDeleteUser(@Param(value = "phone") String phone);

    @Select("update t_management_user set iz_del = 0 where id = #{id}")
    Long updateLogicDeleteUser(@Param(value = "id") Long id);


    @InterceptorIgnore(tenantLine = "true")
    @Select("SELECT t1.`password`, t1.`tenant_id` ,t2.`tenant_name`,t2.`alias` FROM `t_management_user` t1 LEFT JOIN `t_tenant` t2 \n" +
            "on (t1.`tenant_id` = t2.`tenant_id` and t2.`iz_del` =0 )\n" +
            "WHERE t1.`phone`=#{phone} and t1.`axyw_status`=1 and t1.`iz_del` =0")
    List<PhoneTenantDO> selectPhoneTenants(@Param(value = "phone") String phone);

    @Select({
            "<script> " ,
            " select u.id, u.name, u.last_login, r.name as roleName from t_management_user u ",
            " left join t_management_role r on r.id=u.role_id and r.iz_del = 0" +
                    " where u.iz_del = 0 and u.tenant_id = #{tenantId}" +
                    "order by u.last_login desc limit #{pageNum}, #{pageSize}",
            "</script>"
    })
    List<UserEntity> stationPage(int pageNum, int pageSize, String tenantId);

    @Insert({"INSERT INTO `t_management_user` (`id`, `tenant_id`, `name`, `phone`, `email`, `profession`," +
            " `password`, `salt`, `status`, `iz_device`, `pin`, `remark`, `role_id`, " +
            " `last_login`, `created_at`, `created_pin`, `updated_at`, `updated_pin`) " +
            " VALUES (#{user.id}, #{user.tenantId}, #{user.name}, #{user.phone}, #{user.email}, #{user.profession}," +
            " #{user.password}, #{user.salt},#{user.status}, #{user.izDevice}, #{user.pin}, #{user.remark}, #{user.roleId}, " +
            " #{user.lastLogin}, #{user.createdAt}, #{user.createdPin}, #{user.updatedAt}, #{user.updatedPin})"})
    @InterceptorIgnore(tenantLine = "true")
    Integer insertUser(@Param("user") UserDO userDO);

    @Select("select tenant_id,count(id) count from t_management_user where iz_del = 0 group by tenant_id")
    List<TenantCountDO> getCountByTenantId();

    @Select("select role_id,count(id) count from t_management_user where iz_del = 0 group by role_id")
    List<RoleCountDO> getCountByRoleId();
}
