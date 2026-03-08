package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.CarPackageCo;
import com.xyy.ebike.management.api.dto.CarPackageCmd;
import com.xyy.ebike.management.api.query.CarPackagePageQuery;
import com.xyy.ebike.management.app.CarPackageService;
import com.xyy.ebike.management.domain.entity.CarPackageEntity;
import com.xyy.ebike.management.domain.gateway.CarPackageGateway;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 车辆套餐表 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-01-04
 */
@Service
public class CarPackageServiceImpl implements CarPackageService {

    @Resource
    private CarPackageGateway carPackageGateway;

    @Override
    public Boolean add(CarPackageCmd cmd) {
        return carPackageGateway.add(ConvertorHelper.copyProperties(cmd, CarPackageEntity.class));
    }

    @Override
    public Boolean update(CarPackageCmd cmd) {
        return carPackageGateway.update(ConvertorHelper.copyProperties(cmd, CarPackageEntity.class));
    }

    @Override
    public Boolean delete(CarPackageCmd cmd) {
        return carPackageGateway.delete(cmd.getId());
    }

    @Override
    public CarPackageCo getById(CarPackageCmd cmd) {
        return ConvertorHelper.copyProperties(carPackageGateway.getById(cmd.getId()),CarPackageCo.class);
    }

    @Override
    public PageDTO<CarPackageCo> getPageList(CarPackagePageQuery pageQuery) {
        PageDTO<CarPackageEntity> entityPageDTO = carPackageGateway.page(pageQuery.getPageNum(), pageQuery.getPageSize());
        return ConvertorHelper.convert(entityPageDTO,CarPackageCo.class);
    }
}
