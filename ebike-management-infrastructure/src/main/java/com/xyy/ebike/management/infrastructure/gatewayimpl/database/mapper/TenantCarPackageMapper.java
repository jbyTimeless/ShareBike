package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.TenantCarPackageDO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;

/**
 * @author wxd
 * @date 2022-01-10 11:08
 */
public interface TenantCarPackageMapper extends BaseMapper<TenantCarPackageDO> {

    /**
     * 删除租户的车辆套餐
     *
     * @param tenantId
     */
    @InterceptorIgnore(tenantLine = "true")
    @Select("UPDATE t_tenant_car_package SET iz_del = true WHERE iz_del = false AND (tenant_id = #{tenantId})")
    void deleteByTenantId(@Param("tenantId") String tenantId);

    /**
     * 新增车辆套餐
     *
     * @param carPackageId 套餐ID
     * @param tenantId     租户ID
     * @param pin          用户
     * @param now          时间
     */
    @InterceptorIgnore(tenantLine = "true")
    @Insert("INSERT INTO t_tenant_car_package (car_package_id, tenant_id, created_pin, created_at, updated_pin, updated_at) " +
            "VALUES (#{carPackageId}, #{tenantId}, #{pin}, #{now}, #{pin}, #{now})")
    void add(@Param("carPackageId") Long carPackageId, @Param("tenantId") String tenantId, @Param("pin") String pin, @Param("now") LocalDateTime now);

    /**
     * 获取车辆套餐
     *
     * @param tenantId
     * @return
     */
    @InterceptorIgnore(tenantLine = "true")
    @Select("select id,car_package_id,tenant_id from t_tenant_car_package where tenant_id = #{tenantId} and iz_del = false")
    TenantCarPackageDO getByTenantId(String tenantId);
}
