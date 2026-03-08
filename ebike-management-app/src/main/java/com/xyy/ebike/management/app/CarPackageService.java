package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.CarPackageCo;
import com.xyy.ebike.management.api.dto.CarPackageCmd;
import com.xyy.ebike.management.api.query.CarPackagePageQuery;

/**
 * <p>
 * 车辆套餐表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-01-04
 */
public interface CarPackageService {

    /**
     * 新增车辆套餐
     * @param cmd
     * @return
     */
    Boolean add(CarPackageCmd cmd);

    /**
     * 新增车辆套餐
     * @param cmd
     * @return
     */
    Boolean update(CarPackageCmd cmd);

    /**
     * 新增车辆套餐
     * @param cmd
     * @return
     */
    Boolean delete(CarPackageCmd cmd);

    /**
     * 新增车辆套餐
     * @param cmd
     * @return
     */
    CarPackageCo getById(CarPackageCmd cmd);


    /**
     * 新增车辆套餐
     * @param pageQuery
     * @return
     */
    PageDTO<CarPackageCo> getPageList(CarPackagePageQuery pageQuery);
}
