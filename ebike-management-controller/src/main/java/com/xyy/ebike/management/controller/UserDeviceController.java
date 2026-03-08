package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.UserDeviceApi;
import com.xyy.ebike.management.api.clientobject.UserDeviceCO;
import com.xyy.ebike.management.api.dto.UserDeviceAuthorizeCmd;
import com.xyy.ebike.management.api.dto.UserDeviceCmd;
import com.xyy.ebike.management.app.UserDeviceService;


import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName UserDeviceController.java
 * @Description
 * @createTime 2021年11月05日 10:06:00
 */
@RestController
public class UserDeviceController implements UserDeviceApi {
    @Resource
    private UserDeviceService userDeviceService;

    @JProfiler
    @Override
    public Result<List<UserDeviceCO>> getByUserId(UserDeviceCmd cmd) {
        return ResultHelper.success(userDeviceService.getByUserId(cmd.getUserId()));
    }

    @JProfiler
    @Override
    public Result<Integer> authorize(UserDeviceAuthorizeCmd cmd) {
        return ResultHelper.success(userDeviceService.authorize(cmd));
    }

    @JProfiler
    @Override
    public Result<Integer> update(UserDeviceCmd cmd) {
        return ResultHelper.success(userDeviceService.update(cmd));
    }

    @JProfiler
    @Override
    public Result<Boolean> delete(UserDeviceCmd cmd) {
        return null;
    }
}
