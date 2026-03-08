package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.EmployeeTrackEntity;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/6 17:51
 */
public interface EmployeeTrackGateway {

    /**
     * 新增员工轨迹
     * @param entity
     * @return
     */
    Boolean creat(EmployeeTrackEntity entity);

    /**
     * 获取员工轨迹、员工日志
     * @param entity
     * @return
     */
    List<EmployeeTrackEntity> getList(EmployeeTrackEntity entity);

    /**
     * 根据用户pin获取最新一条记录 实时轨迹
     * @param userPins
     * @return
     */
    List<EmployeeTrackEntity> getByUserPin(List<String> userPins);

    /**
     * 获取员工实时轨迹
     * @param userPins
     * @param ids
     * @return
     */
    List<EmployeeTrackEntity> getRealLocal(List<String> userPins,List<Long> ids);

}
