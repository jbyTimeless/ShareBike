package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.CarOperationNumEntity;
import com.xyy.ebike.management.domain.gateway.CarOperationNumGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.BaseDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarOperationNumDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.CarOperationNumMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/14 10:13
 */
@Service
public class CarOperationNumGatewayImpl implements CarOperationNumGateway {

    @Resource
    private CarOperationNumMapper carOperationNumMapper;

    @Override
    public Integer create(CarOperationNumEntity entity) {
        CarOperationNumDO carOperationNumDO = ConvertorHelper.copyProperties(entity, CarOperationNumDO.class);
        return carOperationNumMapper.insert(carOperationNumDO);
    }

    @Override
    public CarOperationNumEntity getByServiceId(CarOperationNumEntity entity) {
        LocalDateTime startDate = LocalDateTime.now().toLocalDate().atTime(0, 0, 0);
        LocalDateTime endDate = LocalDateTime.now().toLocalDate().plusDays(1).atTime(0, 0, 0);
        LambdaQueryWrapper wrapper = new LambdaQueryWrapper<CarOperationNumDO>()
                .eq(StringUtils.isNotNull(entity.getServiceId()), CarOperationNumDO::getServiceId, entity.getServiceId())
                .between(BaseDO::getCreatedAt, startDate, endDate).orderByDesc(BaseDO::getCreatedAt);
        CarOperationNumDO carOperationNumDO = carOperationNumMapper.selectOne(wrapper);
        return ConvertorHelper.copyProperties(carOperationNumDO, CarOperationNumEntity.class);
    }

    @Override
    public Integer update(CarOperationNumEntity entity) {
        return carOperationNumMapper.updateById(ConvertorHelper.copyProperties(entity, CarOperationNumDO.class));
    }

    @Override
    public List<CarOperationNumEntity> getQueryList(CarOperationNumEntity entity) {
        LambdaQueryWrapper queryWrapper = new LambdaQueryWrapper<CarOperationNumDO>()
                .in(StringUtils.isNotEmpty(entity.getServiceIds()), CarOperationNumDO::getServiceId, entity.getServiceIds())
                .between(StringUtils.isNotNull(entity.getStartTime()) && StringUtils.isNotNull(entity.getEndTime()),
                        BaseDO::getCreatedAt, entity.getStartTime(), entity.getEndTime()).orderByAsc(BaseDO::getCreatedAt);
        List<CarOperationNumDO> list = carOperationNumMapper.selectList(queryWrapper);
        return ConvertorHelper.convert(list, CarOperationNumEntity.class);
    }

    @Override
    public List<CarOperationNumEntity> allInToday() {
        LocalDateTime localDateTime = LocalDateTime.now().toLocalDate().atTime(0, 0, 0);
        LambdaQueryWrapper wrapper = new LambdaQueryWrapper<CarOperationNumDO>().ge(StringUtils.isNotNull(localDateTime), BaseDO::getCreatedAt, localDateTime);
        List<CarOperationNumDO> list = carOperationNumMapper.selectList(wrapper);
        return ConvertorHelper.convert(list,CarOperationNumEntity.class);
    }
}
