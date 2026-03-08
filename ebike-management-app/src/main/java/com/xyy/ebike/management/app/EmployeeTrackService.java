package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.EmployeeTrackCo;
import com.xyy.ebike.management.api.dto.EmployeeTrackCmd;
import com.xyy.ebike.management.api.query.EmployeeRealTrackQuery;
import com.xyy.ebike.management.api.query.EmployeeTrackQuery;

import java.util.List;

/**
 * <p>
 * 员工轨迹表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-06
 */
public interface EmployeeTrackService{

    /**
     * 创建员工轨迹
     * @param cmd
     * @return
     */
    Boolean creat(EmployeeTrackCmd cmd);

    /**
     * 获取员工轨迹
     * @param query
     * @return
     */
    List<EmployeeTrackCo> getList(EmployeeTrackQuery query);

    /**
     * 员工实时位置
     * @param query
     * @return
     */
    List<EmployeeTrackCo> getRealLocal(EmployeeRealTrackQuery query);

}
