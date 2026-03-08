package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.domain.entity.RepairConfigEntity;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.RepairConfigDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 报修配置表 Mapper 接口
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-28
 */
@Mapper
public interface RepairConfigMapper extends BaseMapper<RepairConfigDO> {

    @Select("select id, tenant_id,content,type,car_model,iz_stop,created_at,created_pin,updated_at,updated_pin,version,iz_del from t_management_repair_config where tenant_id=#{tenantId} and car_model = #{carModel} and type >= #{minType}")
    @InterceptorIgnore(tenantLine = "true")
    List<RepairConfigEntity> getCommonConfig(@Param("tenantId") String tenantId, @Param("carModel") String carModel, @Param("minType") Integer minType);


    @Select("select id, tenant_id,content,type,car_model,iz_stop,created_at,created_pin,updated_at,updated_pin,version,iz_del from t_management_repair_config where (tenant_id=#{tenantId} or tenant_id='0') and iz_del =0")
    @InterceptorIgnore(tenantLine = "true")
    List<RepairConfigEntity> getAllRepairConfig(@Param("tenantId") String tenantId);



}
