package com.xyy.ebike.management.controller;


import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.RepairConfigApi;
import com.xyy.ebike.management.api.clientobject.RepairItem;
import com.xyy.ebike.management.api.clientobject.RepairListCO;
import com.xyy.ebike.management.api.dto.ClientUserRepairCmd;
import com.xyy.ebike.management.api.dto.RepairConfigCmd;
import com.xyy.ebike.management.api.clientobject.RepairConfigCO;
import com.xyy.ebike.management.api.query.PureQuery;
import com.xyy.ebike.management.api.query.RepairConfigQuery;
import com.xyy.ebike.management.app.RepairConfigService;

import com.xyy.profile.annotation.JProfiler;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * <p>
 * 报修配置表 前端控制器
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-28
 */
@RestController
public class RepairConfigController implements RepairConfigApi {

    @Autowired
    private RepairConfigService repairConfigService;

    @JProfiler
    @Override
    public Result<Integer> create(RepairConfigCmd cmd) {
        return ResultHelper.success(repairConfigService.create(cmd));
    }

    @JProfiler
    @Override
    public Result<Integer> update(RepairConfigCmd cmd) {
        return ResultHelper.success(repairConfigService.update(cmd));
    }

    @JProfiler
    @Override
    public Result<Integer> delete(RepairConfigCmd cmd) {
        return ResultHelper.success(repairConfigService.delete(cmd.getId()));
    }

    @JProfiler
    @Override
    public Result<List<RepairConfigCO>> getList(RepairConfigQuery query) {
        return ResultHelper.success(repairConfigService.getRepairsByModel(query));
    }

    @Override
    public Result<List<RepairListCO>> listByCarModel(RepairConfigQuery query) {
        return ResultHelper.success(repairConfigService.getOwnPerModelRepairs());
    }

    @Override
    public Result<List<String>> repairNames(PureQuery pureQuery) {
        List<String> result = new ArrayList<>();
        List<RepairConfigCO> allRepairConfig = repairConfigService.getAllRepairConfig();
        if(CollectionUtils.isNotEmpty(allRepairConfig)){
            Set<String> existNames = new HashSet<>();
            for (RepairConfigCO repairConfigCO : allRepairConfig) {
                String name = repairConfigCO.getContent();
                if(existNames.contains(name)){
                    continue;
                }
                result.add(name);
                existNames.add(name);
            }
        }
        return ResultHelper.success(result);
    }

    @Override
    public Result<List<RepairItem>> allModelRepairs(PureQuery pureQuery) {
        List<RepairItem> result = new ArrayList<>();
        List<RepairConfigCO> allRepairConfig = repairConfigService.getAllRepairConfig();
        if(CollectionUtils.isNotEmpty(allRepairConfig)){
            for (RepairConfigCO repairConfigCO : allRepairConfig) {
                RepairItem repairItem = new RepairItem();
                repairItem.setId(repairConfigCO.getId());
                repairItem.setContent(repairConfigCO.getContent());
                repairItem.setType(repairConfigCO.getType());
                repairItem.setModel(repairConfigCO.getCarModel());
                repairItem.setIzStop(repairConfigCO.getIzStop());
                result.add(repairItem);
            }
        }
        return ResultHelper.success(result);
    }

    @Override
    public Result<Boolean> saveOrUpdateClientUserRepair(ClientUserRepairCmd cmd) {
        return ResultHelper.success(repairConfigService.saveOrUpdateClientUserRepair(cmd));
    }
}
