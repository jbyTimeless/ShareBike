package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.domain.entity.DeviceEntity;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.DeviceDO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 设备信息表 Mapper 接口
 *
 * @author wxd
 * @date 2021-11-01
 */

public interface DeviceMapper extends BaseMapper<DeviceDO> {

    @Select("SELECT d_version,count(d_version) count FROM t_management_device WHERE tenant_id=#{tenantId} GROUP BY d_version")
    List<DeviceDO> countImeiVersion(@Param("tenantId") String tenantId);

    @Select("SELECT d.imei FROM t_management_device d LEFT JOIN t_management_car_info c ON d.imei\n" +
            " = c.imei WHERE c.service_id = #{serviceId} AND d.d_version = #{version} AND c.tenant_id=#{tenantId} AND d.tenant_id=#{tenantId}")
    List<String> getImeiBydVersionAndServiceId(@Param("version") Long version, @Param("serviceId") Long serviceId, @Param("tenantId") String tenantId);

    @InterceptorIgnore(tenantLine = "true")
    @Insert({"<script> INSERT INTO t_management_device(id,tenant_id,imei,type,d_version,imsi,created_pin,updated_pin) " +
            " VALUES " +
            " <foreach collection=\"list\" item=\"item\" separator=\",\"> \n" +
            "        (#{item.id},#{item.tenantId},#{item.imei},#{item.type},#{item.dVersion},#{item.imsi},#{item.createdPin},#{item.updatedPin}) \n" +
            "    </foreach> \n" +
            " ON DUPLICATE KEY UPDATE" +
            " d_version = values(d_version)," +
            " imsi = values(imsi)," +
            " type = values(type)," +
            " updated_pin = values(updated_pin)," +
            " updated_at = now()" +
            "</script>"})
    Integer saveOrUpdateBatch(@Param("list") List<DeviceEntity> deviceDOList);
        }
