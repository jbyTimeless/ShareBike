package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.ResultHelper;
import com.xyy.ebike.device.paas.api.DeviceInfoApi;
import com.xyy.ebike.device.paas.api.dto.co.CarStatisticsCo;
import com.xyy.ebike.device.paas.api.dto.co.RackCarNumCo;
import com.xyy.ebike.device.paas.api.dto.qry.NoParamQuery;
import com.xyy.ebike.management.domain.entity.CarOperationNumEntity;
import com.xyy.ebike.management.domain.entity.CarStatisticsEntity;
import com.xyy.ebike.management.domain.gateway.rpc.DeviceInfoApiRpc;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/14 14:51
 */
@Service
public class DeviceInfoApiRpcImpl implements DeviceInfoApiRpc {

    @Resource
    private DeviceInfoApi deviceInfoApi;

    @Override
    public List<CarOperationNumEntity> getRackCarNumAll() {
        NoParamQuery query = CommandContextHolder.genParam(NoParamQuery.class);
        List<RackCarNumCo> list = ResultHelper.getResultData(deviceInfoApi.getRackCarNumAll(query));
        return ConvertorHelper.convert(list,CarOperationNumEntity.class);
    }

    @Override
    public List<CarStatisticsEntity> carStatistics() {
        NoParamQuery query = CommandContextHolder.genParam(NoParamQuery.class);
        List<CarStatisticsCo> list = ResultHelper.getResultData(deviceInfoApi.carStatistics(query));
        return ConvertorHelper.convert(list, CarStatisticsEntity.class);
    }
}
