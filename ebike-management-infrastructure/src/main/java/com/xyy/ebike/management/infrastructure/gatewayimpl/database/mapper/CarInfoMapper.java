package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.xyy.ebike.management.domain.entity.CarOperationNumEntity;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarInfoDO;
import com.xyy.ebike.management.infrastructure.config.mybatisplus.mapper.MyBaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 车辆管理
 *
 * @author wxd
 * @date 2021-10-29 11:41
 */
public interface CarInfoMapper extends MyBaseMapper<CarInfoDO> {

    /**
     * 分租户 分服务区获取上架车辆数
     *
     * @return
     */
    @InterceptorIgnore(tenantLine = "true")
    @Select("select tenant_id,service_id,count(1) count from `t_management_car_info` where `service_id`  is not null GROUP BY tenant_id,`service_id` ")
    List<CarOperationNumEntity> getOnlineCarNum();
}
