package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.CommandContext;
import com.xyy.ebike.management.api.clientobject.CarStatisticsCo;
import com.xyy.ebike.management.api.query.CarStatisticsQuery;
import com.xyy.ebike.management.app.CarStatisticsService;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.CarStatisticsEntity;
import com.xyy.ebike.management.domain.gateway.CarStatisticsGateway;
import com.xyy.ebike.management.domain.gateway.rpc.DeviceInfoApiRpc;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 车辆状况统计表 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-14
 */
@Slf4j
@Service
public class CarStatisticsServiceImpl implements CarStatisticsService {

    @Resource
    private CarStatisticsGateway carStatisticsGateway;

    @Resource
    private DeviceInfoApiRpc deviceInfoApiRpc;

    @Override
    public void getCarNumScheduler() {
        log.info("CarStatistics job start");
        List<CarStatisticsEntity> entityList = deviceInfoApiRpc.carStatistics();
        log.info("CarStatistics job getRackCarNumAll data{}:",entityList);
        for (CarStatisticsEntity entity : entityList) {
            // 根据serviceId和tenantId获取数据 今天的数据
            CommandContext commandContext = CommandContextHolder.getCommandContext();
            commandContext.setTenantId(entity.getTenantId());
            CommandContextHolder.setCommandContext(commandContext);
            CarStatisticsEntity carStatisticsEntity = carStatisticsGateway.getByServiceId(entity);
            // 有则更新
            if (StringUtils.isNotNull(carStatisticsEntity)){
                entity.setId(carStatisticsEntity.getId());
                carStatisticsGateway.update(entity);
            }else {
                // 没有则新增
                carStatisticsGateway.create(entity);
            }
        }
    }

    @Override
    public List<CarStatisticsCo> getByQuery(CarStatisticsQuery query) {
        List<CarStatisticsEntity> entityList = carStatisticsGateway.listByQuery(ConvertorHelper.copyProperties(query,CarStatisticsEntity.class));
        return ConvertorHelper.convert(entityList,CarStatisticsCo.class);
    }
}
