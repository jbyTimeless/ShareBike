package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.BatteryTypeApi;
import com.xyy.ebike.management.api.clientobject.BatteryTypeCo;
import com.xyy.ebike.management.api.dto.BatteryTypeCmd;
import com.xyy.ebike.management.api.query.BatteryTypeQuery;
import com.xyy.ebike.management.app.BatteryTypeService;


import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 电池型号
 *
 * @author wxd
 * @date 2021-10-27 14:08
 */
@RestController
@Slf4j
public class BatteryTypeController implements BatteryTypeApi {

    @Autowired
    private BatteryTypeService batteryTypeService;

    @JProfiler
    @Override
    public Result<Integer> add(BatteryTypeCmd batteryTypeCmd) {
        return ResultHelper.success(batteryTypeService.add(batteryTypeCmd));
    }

    @JProfiler
    @Override
    public Result<List<BatteryTypeCo>> getBatteryTypeList(BatteryTypeQuery query) {
        return ResultHelper.success(batteryTypeService.getBatteryTypeList());
    }
}
