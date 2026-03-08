package com.xyy.ebike.management.domain.gateway.rpc;

import com.xyy.ebike.management.domain.entity.CarOperationNumEntity;
import com.xyy.ebike.management.domain.entity.CarStatisticsEntity;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/14 14:47
 */
public interface DeviceInfoApiRpc {

    List<CarOperationNumEntity> getRackCarNumAll();

    List<CarStatisticsEntity> carStatistics();
}
