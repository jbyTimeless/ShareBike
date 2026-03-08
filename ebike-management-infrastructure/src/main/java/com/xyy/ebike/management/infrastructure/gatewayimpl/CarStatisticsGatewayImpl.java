package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.utils.DateUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.CarStatisticsEntity;
import com.xyy.ebike.management.domain.gateway.CarStatisticsGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.BaseDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarStatisticsDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.CarStatisticsMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/14 17:05
 */
@Service
public class CarStatisticsGatewayImpl implements CarStatisticsGateway {

    @Resource
    private CarStatisticsMapper carStatisticsMapper;

    @Override
    public Integer create(CarStatisticsEntity entity) {
        CarStatisticsDO carStatisticsDO = ConvertorHelper.copyProperties(entity,CarStatisticsDO.class);
        return carStatisticsMapper.insert(carStatisticsDO);
    }

    @Override
    public Integer update(CarStatisticsEntity entity) {
        CarStatisticsDO carStatisticsDO = ConvertorHelper.copyProperties(entity,CarStatisticsDO.class);
        return carStatisticsMapper.updateById(carStatisticsDO);
    }

    @Override
    public CarStatisticsEntity getByServiceId(CarStatisticsEntity entity) {
        List<LocalDateTime> times = DateUtils.OneHourSplit();
        LambdaQueryWrapper wrapper = new LambdaQueryWrapper<CarStatisticsDO>()
                .eq(StringUtils.isNotNull(entity.getServiceId()),CarStatisticsDO::getServiceId,entity.getServiceId())
                .between(BaseDO::getCreatedAt,times.get(0),times.get(1)).orderByDesc(BaseDO::getCreatedAt);
        CarStatisticsDO carStatisticsDO = carStatisticsMapper.selectOne(wrapper);
        return ConvertorHelper.copyProperties(carStatisticsDO,CarStatisticsEntity.class);
    }

    @Override
    public List<CarStatisticsEntity> listByQuery(CarStatisticsEntity entity) {
        LocalDateTime nowTime = LocalDateTime.now();
        LocalDateTime endTime = nowTime.toLocalDate().atTime(nowTime.getHour(),59,0);
        LocalDateTime startTime = nowTime.toLocalDate().minusDays(1).atTime(nowTime.plusHours(1).getHour(),0,0);
        LambdaQueryWrapper wrapper = new LambdaQueryWrapper<CarStatisticsDO>()
                .in(StringUtils.isNotEmpty(entity.getServiceIds()),CarStatisticsDO::getServiceId,entity.getServiceIds())
                .between(BaseDO::getCreatedAt,startTime,endTime).orderByAsc(BaseDO::getCreatedAt);
        List<CarStatisticsDO> carStatisticsDOS = carStatisticsMapper.selectList(wrapper);
        return ConvertorHelper.convert(carStatisticsDOS,CarStatisticsEntity.class);
    }

}
