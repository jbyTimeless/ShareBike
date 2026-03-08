package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.CarRestBatteryCO;
import com.xyy.ebike.management.api.clientobject.VoltagePlanCo;
import com.xyy.ebike.management.api.dto.CarRestBatteryCmd;
import com.xyy.ebike.management.api.dto.ImeiCmd;
import com.xyy.ebike.management.api.dto.VoltagePlanBindCarCmd;
import com.xyy.ebike.management.api.dto.VoltagePlanCmd;
import com.xyy.ebike.management.api.query.VoltagePlanPageQuery;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.Valid;
import java.util.List;

/**
 * 电压方案外部访问接口
 *
 * @author wxd
 * @date 2021-10-26 17:43
 */
@FeignClient(name = "ebike-management", contextId = "voltagePlan")
public interface VoltagePlanApi {

    /**
     * 新增电压方案
     *
     * @param voltagePlanCmd 入参
     * @return 出参
     */
    @PostMapping("voltage-plan/add")
    Result<Integer> add(@RequestBody @Validated(CreateGroup.class) VoltagePlanCmd voltagePlanCmd);

    /**
     * 更新
     *
     * @param voltagePlanCmd 参数
     * @return 结果
     */
    @PostMapping("voltage-plan/update")
    Result<Integer> update(@RequestBody @Validated(UpdateGroup.class) VoltagePlanCmd voltagePlanCmd);

    /**
     * 删除
     *
     * @param voltagePlanCmd 参数
     * @return 结果
     */
    @PostMapping("voltage-plan/del")
    Result<Integer> delete(@RequestBody @Validated(DeleteGroup.class) VoltagePlanCmd voltagePlanCmd);


    /**
     * 电压方案分页查询
     *
     * @param pageQuery 分页参数
     * @return 分页数据结果
     */
    @PostMapping("voltage-plan/page")
    Result<PageDTO<VoltagePlanCo>> page(@RequestBody VoltagePlanPageQuery pageQuery);

    /**
     * 电压方案查询
     *
     * @param cmd 入参
     * @return 数据结果
     */
    @PostMapping("voltage-plan/list")
    Result<List<VoltagePlanCo>> list(@RequestBody VoltagePlanCmd cmd);

    /**
     * 绑定车辆
     *
     * @param voltagePlanBindCarCmd 入参
     * @return 出参
     */
    @PostMapping(value = "voltage-plan/bind-car")
    Result<Integer> bind(@Valid @RequestBody VoltagePlanBindCarCmd voltagePlanBindCarCmd);

    /**
     * 获取车辆剩余电量
     *
     * @param cmd
     * @return
     */
    @PostMapping("voltage-plan/get-rest-battery")
    Result<CarRestBatteryCO> getRestBattery(@Valid @RequestBody CarRestBatteryCmd cmd);

    /**
     * 根据主键获取详情
     * @param voltagePlanCmd
     * @return
     */
    @PostMapping("voltage-plan/get-by-id")
    Result<VoltagePlanCo> getById(@RequestBody @Validated(QueryGroup.class) VoltagePlanCmd voltagePlanCmd);

    /**
     * 根据设备号获取详情
     * @param imeiCmd
     * @return
     */
    @PostMapping("voltage-plan/get-by-imei")
    Result<VoltagePlanCo> getByImei(@RequestBody @Validated ImeiCmd imeiCmd);

}
