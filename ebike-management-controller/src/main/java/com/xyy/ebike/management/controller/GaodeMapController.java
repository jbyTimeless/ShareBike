package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.GaodeMapApi;
import com.xyy.ebike.management.api.dto.GaodeMapCmd;
import com.xyy.ebike.management.app.GaodeMapService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GaodeMapController.java
 * @Description
 * @createTime 2021年12月30日 14:07:00
 */
@RestController
public class GaodeMapController implements GaodeMapApi {
    @Resource
    private GaodeMapService gaodeMapService;
    @Override
    public Result<GaodeMapCmd> getAddressByLocation(GaodeMapCmd cmd) {
        return ResultHelper.success(gaodeMapService.getAddressByLocation(cmd));
    }

    @JProfiler
    @Override
    public Result<GaodeMapCmd> getLocationByAddress(GaodeMapCmd cmd) {
        return ResultHelper.success(gaodeMapService.getLocationByAddress(cmd));
    }
}
