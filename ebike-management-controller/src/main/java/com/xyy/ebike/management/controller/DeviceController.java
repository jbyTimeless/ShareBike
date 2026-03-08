package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.DeviceApi;
import com.xyy.ebike.management.api.dto.DeviceCmd;
import com.xyy.ebike.management.app.DeviceService;


import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author wxd
 * @date 2021-11-18 14:58
 */
@RestController
public class DeviceController implements DeviceApi {

    @Resource
    private DeviceService deviceService;

    @Override
    @JProfiler
    public Result<Boolean> saveOrUpdate(DeviceCmd cmd) {
        return ResultHelper.success(deviceService.saveOrUpdate(cmd));
    }

}
