package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.CarPackageEntity;
import com.xyy.ebike.management.domain.gateway.CarPackageGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarPackageDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.CarPackageMapper;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/1/4 15:25
 */
@Service
public class CarPackageGatewayImpl implements CarPackageGateway {

    @Resource
    private CarPackageMapper carPackageMapper;

    @JProfiler
    @Override
    public Boolean add(CarPackageEntity entity) {
        int count = carPackageMapper.insert(ConvertorHelper.copyProperties(entity, CarPackageDO.class));
        return count > 0;
    }

    @JProfiler
    @Override
    public Boolean update(CarPackageEntity entity) {
        int count = carPackageMapper.updateById(ConvertorHelper.copyProperties(entity, CarPackageDO.class));
        return count > 0;
    }

    @JProfiler
    @Override
    public Boolean delete(Long id) {
        int count = carPackageMapper.deleteById(id);
        return count > 0;
    }

    @JProfiler
    @Override
    public CarPackageEntity getById(Long id) {
        return ConvertorHelper.copyProperties(carPackageMapper.selectById(id),CarPackageEntity.class);
    }

    @JProfiler
    @Override
    public PageDTO<CarPackageEntity> page(Integer pageNum, Integer pageSize) {
        Page page = new Page(pageNum,pageSize);
        Page<CarPackageDO> packageDOPage = carPackageMapper.selectPage(page,null);
        return ConvertorHelper.convert(packageDOPage,CarPackageEntity.class);
    }
}
