package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.TenantBatteryServerDO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author liu'jia'qing
 * @description
 * @date 2022/8/30 17:21
 */
public interface TenantBatteryServerMapper  extends BaseMapper<TenantBatteryServerDO> {

    @Select("select id,tenant_id,app_id,`key` from t_tenant_battery_server")
    @InterceptorIgnore(tenantLine = "true")
    List<TenantBatteryServerDO> getAllConfig();

    @Select("select id,tenant_id,app_id,`key` from t_tenant_battery_server where app_id = #{appId}")
    @InterceptorIgnore(tenantLine = "true")
    List<TenantBatteryServerDO> getByAppId(@Param("appId") String appId);




}
