package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.CarPackageEntity;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/1/4 15:24
 */
public interface CarPackageGateway {

    /**
     * 新增车辆套餐
     * @param entity
     * @return
     */
    Boolean add(CarPackageEntity entity);

    /**
     * 更新车辆套餐
     * @param entity
     * @return
     */
    Boolean update(CarPackageEntity entity);

    /**
     * 删除车辆套餐
     * @param id
     * @return
     */
    Boolean delete(Long id);

    /**
     * 根据id获取车辆套餐
     * @param id
     * @return
     */
    CarPackageEntity getById(Long id);

    /**
     * 车辆套餐列表
     * @return
     */
    PageDTO<CarPackageEntity> page(Integer pageNum, Integer pageSize);
}
