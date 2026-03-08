package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.CommandContext;
import com.xyy.ebike.management.api.clientobject.CarOperationNumCo;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.query.CarOperationNumQuery;
import com.xyy.ebike.management.app.CarOperationNumService;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.CarOperationNumEntity;
import com.xyy.ebike.management.domain.entity.TenantEntity;
import com.xyy.ebike.management.domain.gateway.CarInfoGateway;
import com.xyy.ebike.management.domain.gateway.CarOperationNumGateway;
import com.xyy.ebike.management.domain.gateway.TenantGateway;
import com.xyy.ebike.management.domain.gateway.rpc.DeviceInfoApiRpc;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 每日运营车辆数统计表 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-11
 */
@Slf4j
@Service
public class CarOperationNumServiceImpl implements CarOperationNumService {

    @Resource
    private CarOperationNumGateway carOperationNumGateway;

    @Resource
    private DeviceInfoApiRpc deviceInfoApiRpc;

    @Resource
    private CarInfoGateway carInfoGateway;

    @Resource
    private TenantGateway tenantGateway;

    @Override
    public void getCarNumScheduler() {
        log.info("CarOperationNum job start");
//        List<CarOperationNumEntity> entityList = deviceInfoApiRpc.getRackCarNumAll();
        List<CarOperationNumEntity> entityList = carInfoGateway.getOnlineCarNum();
        log.info("CarOperationNum job getRackCarNumAll data{}:", entityList);
        for (CarOperationNumEntity entity : entityList) {
            // 根据serviceId和tenantId获取数据 今天的数据
            CommandContext commandContext = CommandContextHolder.getCommandContext();
            commandContext.setTenantId(entity.getTenantId());
            CommandContextHolder.setCommandContext(commandContext);
            CarOperationNumEntity carOperationNumEntity = carOperationNumGateway.getByServiceId(entity);
            // 有则更新
            if (StringUtils.isNotNull(carOperationNumEntity)) {
                if (entity.getCount() > carOperationNumEntity.getCount()) {
                    carOperationNumEntity.setCount(entity.getCount());
                    carOperationNumGateway.update(carOperationNumEntity);
                }
            } else {
                // 没有则新增
                carOperationNumGateway.create(entity);
            }
        }
    }

    @Override
    public List<CarOperationNumCo> getListByQuery(CarOperationNumQuery query) {
        List<CarOperationNumEntity> entityList = carOperationNumGateway.getQueryList(ConvertorHelper.copyProperties(query, CarOperationNumEntity.class));
        List<CarOperationNumCo> coList = ConvertorHelper.convert(entityList, CarOperationNumCo.class);
        return coList;
    }

    @Override
    public List<CarOperationNumCo> getTodayList(BaseCmd cmd) {
        List<CarOperationNumCo> result = new ArrayList<>();
        List<TenantEntity> tenantEntities = tenantGateway.selectAllList();
        for (TenantEntity entity : tenantEntities) {
            CommandContext commandContext = CommandContextHolder.getCommandContext();
            commandContext.setTenantId(entity.getTenantId());
            CommandContextHolder.setCommandContext(commandContext);
            List<CarOperationNumEntity> list = carOperationNumGateway.allInToday();
            result.addAll(ConvertorHelper.convert(list, CarOperationNumCo.class));
        }
        return result;
    }
}
