package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.clientobject.BatteryTypeCo;
import com.xyy.ebike.management.api.dto.BatteryTypeCmd;
import com.xyy.ebike.management.app.BatteryTypeService;
import com.xyy.ebike.management.domain.entity.BatteryTypeEntity;
import com.xyy.ebike.management.domain.gateway.BatteryTypeGateway;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 电池型号
 *
 * @author wxd
 * @date 2021-10-27 14:19
 */
@Service
@Slf4j
public class BatteryTypeServiceImpl implements BatteryTypeService {

    @Autowired
    private BatteryTypeGateway batteryTypeGateway;


    @JProfiler
    @Override
    public Integer add(BatteryTypeCmd cmd) {
        return batteryTypeGateway.add(ConvertorHelper.copyProperties(cmd, BatteryTypeEntity.class));
    }

    @JProfiler
    @Override
    public List<BatteryTypeCo> getBatteryTypeList() {
        return ConvertorHelper.convert(batteryTypeGateway.getBatteryTypeList(), BatteryTypeCo.class);
    }
}
