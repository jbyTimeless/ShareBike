package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.VoltagePlanApi;
import com.xyy.ebike.management.api.clientobject.CarRestBatteryCO;
import com.xyy.ebike.management.api.clientobject.VoltagePlanCo;
import com.xyy.ebike.management.api.dto.CarRestBatteryCmd;
import com.xyy.ebike.management.api.dto.ImeiCmd;
import com.xyy.ebike.management.api.dto.VoltagePlanBindCarCmd;
import com.xyy.ebike.management.api.dto.VoltagePlanCmd;
import com.xyy.ebike.management.api.query.VoltagePlanPageQuery;
import com.xyy.ebike.management.app.VoltagePlanService;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;


/**
 * 电压方案Controller
 *
 * @author wxd
 * @date 2021-10-26 17:37
 */
@RestController
@Slf4j
public class VoltagePlanController implements VoltagePlanApi {

    @Resource
    private VoltagePlanService voltagePlanService;

    @JProfiler
    @Override
    public Result<Integer> add(VoltagePlanCmd voltagePlanCmd) {
        return ResultHelper.success(voltagePlanService.add(voltagePlanCmd));
    }

    @JProfiler
    @Override
    public Result<Integer> update(VoltagePlanCmd voltagePlanCmd) {
        return ResultHelper.success(voltagePlanService.update(voltagePlanCmd));
    }

    @JProfiler
    @Override
    public Result<Integer> delete(VoltagePlanCmd voltagePlanCmd) {
        return ResultHelper.success(voltagePlanService.delete(voltagePlanCmd.getId()));
    }

    @JProfiler
    @Override
    public Result<PageDTO<VoltagePlanCo>> page(VoltagePlanPageQuery pageQuery) {
        return ResultHelper.success(voltagePlanService.page(pageQuery));
    }

    @JProfiler
    @Override
    public Result<List<VoltagePlanCo>> list(VoltagePlanCmd cmd) {
        return ResultHelper.success(voltagePlanService.list(cmd));
    }

    @JProfiler
    @Override
    public Result<Integer> bind(VoltagePlanBindCarCmd cmd) {
        return ResultHelper.success(voltagePlanService.bind(cmd.getId(), cmd.getCarIds()));
    }

    @Override
    public Result<CarRestBatteryCO> getRestBattery(CarRestBatteryCmd cmd) {
        return ResultHelper.success(voltagePlanService.getRestBattery(cmd));
    }

    @JProfiler
    @Override
    public Result<VoltagePlanCo> getById(VoltagePlanCmd voltagePlanCmd) {
        return ResultHelper.success(voltagePlanService.getById(voltagePlanCmd.getId()));
    }

    @JProfiler
    @Override
    public Result<VoltagePlanCo> getByImei(ImeiCmd imeiCmd){
        return ResultHelper.success(voltagePlanService.getByImei(imeiCmd));
    }
}
