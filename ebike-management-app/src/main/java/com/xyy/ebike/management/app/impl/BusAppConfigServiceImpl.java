package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.clientobject.BusAppConfigCo;
import com.xyy.ebike.management.api.clientobject.ChangeBatteryConfigCo;
import com.xyy.ebike.management.api.clientobject.MoveCarConfigCo;
import com.xyy.ebike.management.api.dto.BusAppConfigCmd;
import com.xyy.ebike.management.app.BusAppConfigService;
import com.xyy.ebike.management.domain.entity.ChangeBatteryConfigEntity;
import com.xyy.ebike.management.domain.entity.MoveCarConfigEntity;
import com.xyy.ebike.management.domain.gateway.ChangeBatteryGateway;
import com.xyy.ebike.management.domain.gateway.MoveCarGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * @author wxd
 * @date 2021-11-22 10:43
 */
@Service
public class BusAppConfigServiceImpl implements BusAppConfigService {

    @Resource
    private MoveCarGateway moveCarGateway;

    @Resource
    private ChangeBatteryGateway changeBatteryGateway;

    @JProfiler
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean addOrUpdate(BusAppConfigCmd cmd) {
        if (cmd.getBatteryConfigCmd() != null) {
            changeBatteryGateway.addOrUpdate(ConvertorHelper.copyProperties(cmd.getBatteryConfigCmd(), ChangeBatteryConfigEntity.class).setRoleId(cmd.getRoleId()));
        }
        if (cmd.getCarConfigCmd() != null) {
            moveCarGateway.addOrUpdate(ConvertorHelper.copyProperties(cmd.getCarConfigCmd(), MoveCarConfigEntity.class).setRoleId(cmd.getRoleId()));
        }
        return true;
    }

    @JProfiler
    @Override
    public Boolean update(BusAppConfigCmd cmd) {
        changeBatteryGateway.update(ConvertorHelper.copyProperties(cmd.getBatteryConfigCmd(), ChangeBatteryConfigEntity.class));
        moveCarGateway.update(ConvertorHelper.copyProperties(cmd.getCarConfigCmd(), MoveCarConfigEntity.class));
        return true;
    }

    @JProfiler
    @Override
    public BusAppConfigCo get(BusAppConfigCmd cmd) {
        BusAppConfigCo busAppConfigCo = new BusAppConfigCo();
        busAppConfigCo.setChangeBatteryConfigCo(ConvertorHelper.copyProperties(changeBatteryGateway.get(cmd.getRoleId()), ChangeBatteryConfigCo.class));
        busAppConfigCo.setMoveCarConfigCo(ConvertorHelper.copyProperties(moveCarGateway.get(cmd.getRoleId()), MoveCarConfigCo.class));
        return busAppConfigCo;
    }
}
