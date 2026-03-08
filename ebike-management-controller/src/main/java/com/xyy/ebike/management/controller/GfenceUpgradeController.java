package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.GfenceUpgradeApi;
import com.xyy.ebike.management.api.clientobject.GfenceUpgradeCO;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.GfenceUpgradeCmd;
import com.xyy.ebike.management.api.dto.GfenceUpgradeServiceIdCmd;
import com.xyy.ebike.management.api.dto.GfenceUpgradeVersionResCmd;
import com.xyy.ebike.management.api.dto.SendUpgradeCmdResCmd;
import com.xyy.ebike.management.app.GfenceUpgradeService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2021/12/13 16:05
 */
@RestController
public class GfenceUpgradeController implements GfenceUpgradeApi {

    @Resource
    private GfenceUpgradeService gfenceUpgradeService;

    @JProfiler
    @Override
    public Result<Boolean> createTask(GfenceUpgradeCmd cmd) {
        return ResultHelper.success(gfenceUpgradeService.createTask(cmd));
    }

    @JProfiler
    @Override
    public void gfenceUpgradeNow(GfenceUpgradeServiceIdCmd cmd) {
        gfenceUpgradeService.gfenceUpgradeNow(cmd.getServiceId());
    }

    @Override
    public Result<GfenceUpgradeCO> getConfig(GfenceUpgradeServiceIdCmd cmd) {
        return ResultHelper.success(gfenceUpgradeService.getConfig(cmd));
    }

    @JProfiler
    @Override
    public Result<Boolean> fenceSendCmdRes(SendUpgradeCmdResCmd cmd) {
        gfenceUpgradeService.fenceSendCmdRes(cmd);
        return ResultHelper.success();
    }

    @JProfiler
    @Override
    public Result<Boolean> fenceVersionRes(GfenceUpgradeVersionResCmd cmd) {
        gfenceUpgradeService.fenceVersionRes(cmd);
        return ResultHelper.success();
    }


}
