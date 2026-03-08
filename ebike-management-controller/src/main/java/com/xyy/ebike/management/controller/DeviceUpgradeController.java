package com.xyy.ebike.management.controller;


import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.DeviceUpgradeApi;
import com.xyy.ebike.management.api.clientobject.DeviceImeiVersionCo;
import com.xyy.ebike.management.api.clientobject.DeviceUpgradeListCo;
import com.xyy.ebike.management.api.clientobject.DeviceUpgradeRecordCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.DeviceExportImeiQuery;
import com.xyy.ebike.management.api.query.DeviceImeiVersionQuery;
import com.xyy.ebike.management.api.query.DeviceUpgradePageQuery;
import com.xyy.ebike.management.api.query.DeviceUpgradeRecordPageQuery;
import com.xyy.ebike.management.app.DeviceUpgradeService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * <p>
 * 设备固件升级配置 前端控制器
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-07
 */
@RestController
public class DeviceUpgradeController implements DeviceUpgradeApi {

    @Autowired
    private DeviceUpgradeService deviceUpgradeService;

    @Resource
    private HttpServletResponse response;

    @JProfiler
    @Override
    public Result<Boolean> deviceUpgradeLogin(DeviceUpgradeLoginCmd cmd) {
        deviceUpgradeService.deviceUpgradeLogin(cmd);
        return ResultHelper.success();
    }

    @JProfiler
    @Override
    public Result<Boolean> deviceSendCmdRes(SendUpgradeCmdResCmd cmd) {
        deviceUpgradeService.deviceSendCmdRes(cmd);
        return ResultHelper.success();
    }


    @JProfiler
    @Override
    public Result<Boolean> upgradeScheduler(DeviceUpgradeSchedulerCmd cmd) {
        deviceUpgradeService.upgradeScheduler();
        return ResultHelper.success();
    }

    @JProfiler
    @Override
    public Result<Boolean> creat(DeviceUpgradeCmd cmd) {
        return ResultHelper.success(deviceUpgradeService.creatTask(cmd));
    }

    @JProfiler
    @Override
    public Result<List<DeviceImeiVersionCo>> countImeiVersion(DeviceImeiVersionQuery query) {
        return ResultHelper.success(deviceUpgradeService.countImeiVersion(query));
    }

    @JProfiler
    @Override
    public void exportImei(DeviceExportImeiQuery query) {
        deviceUpgradeService.exportImei(query.getDeviceVersion(), response);
    }

    @JProfiler
    @Override
    public Result<PageDTO<DeviceUpgradeListCo>> getPageList(DeviceUpgradePageQuery pageQuery) {
        return ResultHelper.success(deviceUpgradeService.getPageList(pageQuery));
    }

    @JProfiler
    @Override
    public Result<PageDTO<DeviceUpgradeRecordCo>> getRecordPageList(DeviceUpgradeRecordPageQuery pageQuery) {
        return ResultHelper.success(deviceUpgradeService.getRecordPageList(pageQuery));
    }

    @JProfiler
    @Override
    public Result<Boolean> stopOrRecoverUpgrade(DeviceUpgradeButtonCmd cmd) {
        return ResultHelper.success(deviceUpgradeService.stopOrRecoverUpgrade(cmd));
    }

    @JProfiler
    @Override
    public Result<Boolean> upgradeNow(DeviceUpgradeButtonCmd cmd) {
        return ResultHelper.success(deviceUpgradeService.upgradeNow(cmd));
    }
}
