package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.clientobject.RepairConfigCO;
import com.xyy.ebike.management.api.clientobject.RepairListCO;
import com.xyy.ebike.management.api.dto.ClientUserRepairCmd;
import com.xyy.ebike.management.api.dto.RepairConfigCmd;
import com.xyy.ebike.management.api.query.RepairConfigQuery;
import com.xyy.ebike.management.app.RepairConfigService;
import com.xyy.ebike.management.domain.entity.ClientUserRepairEntity;
import com.xyy.ebike.management.domain.entity.RepairConfigEntity;
import com.xyy.ebike.management.domain.gateway.ClientUserRepairGateway;
import com.xyy.ebike.management.domain.gateway.RepairConfigGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 报修配置表 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-28
 */
@Service
public class RepairConfigServiceImpl implements RepairConfigService {

    @Autowired
    private RepairConfigGateway repairConfigGateway;

    @Resource
    private ClientUserRepairGateway clientUserRepairGateway;

    @JProfiler
    @Override
    public Integer create(RepairConfigCmd cmd) {
        return repairConfigGateway.create(ConvertorHelper.copyProperties(cmd, RepairConfigEntity.class));
    }

    @JProfiler
    @Override
    public Integer update(RepairConfigCmd cmd) {
        return repairConfigGateway.update(ConvertorHelper.copyProperties(cmd, RepairConfigEntity.class));
    }

    @JProfiler
    @Override
    public Integer delete(Long id) {
        return repairConfigGateway.delete(id);
    }

    @JProfiler
    @Override
    public List<RepairConfigCO> getRepairsByModel(RepairConfigQuery query) {
        return ConvertorHelper.convert(repairConfigGateway.getRepairsByModel(query.getCarModel()), RepairConfigCO.class);
    }

    @Override
    public List<RepairListCO> getOwnPerModelRepairs() {
        return ConvertorHelper.convert(repairConfigGateway.getOwnPerModelRepairs(), RepairListCO.class);
    }

    @Override
    public List<RepairConfigCO> getAllRepairConfig() {
        return ConvertorHelper.convert(repairConfigGateway.getAllRepairConfig(), RepairConfigCO.class);
    }

    @Override
    public Boolean saveOrUpdateClientUserRepair(ClientUserRepairCmd cmd) {
        return clientUserRepairGateway.saveOrUpdate(ConvertorHelper.copyProperties(cmd, ClientUserRepairEntity.class));
    }
}
