package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.CarStatisticsEntity;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/14 17:05
 */
public interface CarStatisticsGateway {

    /**
     * 新增
     *
     * @param entity
     * @return
     */
    Integer create(CarStatisticsEntity entity);

    /**
     * 修改
     *
     * @param entity
     * @return
     */
    Integer update(CarStatisticsEntity entity);

    /**
     * 根据serviceID查询
     *
     * @param entity
     * @return
     */
    CarStatisticsEntity getByServiceId(CarStatisticsEntity entity);

    /**
     * 查询统计数据
     * @param entity
     * @return
     */
    List<CarStatisticsEntity> listByQuery(CarStatisticsEntity entity);

}
