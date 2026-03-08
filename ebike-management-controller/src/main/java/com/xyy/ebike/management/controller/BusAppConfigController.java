package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.BusAppConfigApi;
import com.xyy.ebike.management.api.clientobject.BusAppConfigCo;
import com.xyy.ebike.management.api.dto.BusAppConfigCmd;
import com.xyy.ebike.management.app.BusAppConfigService;


import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author wxd
 * @date 2021-11-22 10:41
 */
@RestController
public class BusAppConfigController implements BusAppConfigApi {

    @Resource
    private BusAppConfigService busAppConfigService;

    @JProfiler
    @Override
    public Result<Boolean> addOrUpdate(BusAppConfigCmd cmd) {
        return ResultHelper.success(busAppConfigService.addOrUpdate(cmd));
    }

    @JProfiler
    @Override
    public Result<Boolean> update(BusAppConfigCmd cmd) {
        return ResultHelper.success(busAppConfigService.update(cmd));
    }

    @JProfiler
    @Override
    public Result<BusAppConfigCo> get(BusAppConfigCmd cmd) {
        return ResultHelper.success(busAppConfigService.get(cmd));
    }

}
