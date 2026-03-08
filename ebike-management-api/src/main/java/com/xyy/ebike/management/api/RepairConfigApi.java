package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.RepairConfigCO;
import com.xyy.ebike.management.api.clientobject.RepairItem;
import com.xyy.ebike.management.api.clientobject.RepairListCO;
import com.xyy.ebike.management.api.dto.ClientUserRepairCmd;
import com.xyy.ebike.management.api.dto.RepairConfigCmd;
import com.xyy.ebike.management.api.query.PureQuery;
import com.xyy.ebike.management.api.query.RepairConfigQuery;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/28 14:11
 */
@FeignClient(name = "ebike-management", contextId = "repairConfig")
public interface RepairConfigApi {

    @PostMapping("repair-config/add")
    Result<Integer> create(@RequestBody @Validated(CreateGroup.class) RepairConfigCmd cmd);

    @PostMapping("repair-config/update")
    Result<Integer> update(@RequestBody @Validated(UpdateGroup.class) RepairConfigCmd cmd);

    @PostMapping("repair-config/del")
    Result<Integer> delete(@RequestBody @Validated(DeleteGroup.class) RepairConfigCmd cmd);

    @PostMapping("repair-config/list")
    Result<List<RepairConfigCO>> getList(@RequestBody RepairConfigQuery query);

    @PostMapping("repair-config/listByCarModel")
    Result<List<RepairListCO>> listByCarModel(@RequestBody RepairConfigQuery query);

    /**
     * 所有报修项名称集合（含中控报修项）
     *
     * @param pureQuery
     * @return
     */
    @PostMapping("repair-config/repairNames")
    Result<List<String>> repairNames(@RequestBody PureQuery pureQuery);

    /**
     * 所有车型报修项集合（含中控报修项）
     *
     * @param pureQuery
     * @return
     */
    @PostMapping("repair-config/allModelRepairs")
    Result<List<RepairItem>> allModelRepairs(@RequestBody PureQuery pureQuery);

    /**
     * C端用户报修项设置
     *
     * @param cmd 报修项目ID
     * @return
     */
    @PostMapping("repair-config/client-user/save")
    Result<Boolean> saveOrUpdateClientUserRepair(@RequestBody @Validated ClientUserRepairCmd cmd);

}
