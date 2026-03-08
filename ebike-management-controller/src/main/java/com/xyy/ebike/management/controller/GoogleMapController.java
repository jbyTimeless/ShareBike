package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.GoogleMapApi;
import com.xyy.ebike.management.api.dto.GoogleMapCmd;
import com.xyy.ebike.management.app.GoogleMapService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GoogleMapController.java
 * @Description
 * @createTime 2021年12月30日 14:07:00
 */
@RestController
public class GoogleMapController implements GoogleMapApi {
    @Resource
    private GoogleMapService googleMapService;
    @JProfiler
    @Override
    public Result<GoogleMapCmd> getAddressByLocation(GoogleMapCmd cmd) {
        return ResultHelper.success(googleMapService.getAddressByLocation(cmd));
    }

    @JProfiler
    @Override
    public Result<GoogleMapCmd> getLocationByAddress(GoogleMapCmd cmd) {
        return ResultHelper.success(googleMapService.getLocationByAddress(cmd));
    }
}
