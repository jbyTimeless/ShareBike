package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.EmployeeTrackDO;
import org.apache.ibatis.annotations.Select;

import java.util.Map;

/**
 * <p>
 * 员工轨迹表 Mapper 接口
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-06
 */
public interface EmployeeTrackMapper extends BaseMapper<EmployeeTrackDO> {

    @Select("select user_pin,max(id) as id from t_management_employee_track ORDER BY created_at DESC ")
    Map<String,EmployeeTrackDO> getListByUserPin();
}
