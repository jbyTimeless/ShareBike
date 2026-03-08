package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.CarOperationNumEntity;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/14 10:13
 */
public interface CarOperationNumGateway {

    /**
     * 新增车辆计数
     * @param entity
     * @return
     */
    Integer create(CarOperationNumEntity entity);

    /**
     * 根据serviceId获取数据
     * @param entity
     * @return
     */
    CarOperationNumEntity getByServiceId(CarOperationNumEntity entity);

    /**
     * 更新车辆数
     * @param entity
     * @return
     */
    Integer update(CarOperationNumEntity entity);

    /**
     * 获取车辆数曲线图
     * @param entity
     * @return
     */
    List<CarOperationNumEntity> getQueryList(CarOperationNumEntity entity);

    /**
     * 当天的所有记录
     * @return
     */
    List<CarOperationNumEntity> allInToday();
}
