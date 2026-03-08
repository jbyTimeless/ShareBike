package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.VoiceUpgradeApi;
import com.xyy.ebike.management.api.clientobject.VoiceUpgradeCo;
import com.xyy.ebike.management.api.clientobject.VoiceUpgradeRecordCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.VoiceUpgradePageQuery;
import com.xyy.ebike.management.api.query.VoiceUpgradeRecodePageQuery;
import com.xyy.ebike.management.app.VoiceUpgradeService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author liu'jia'qing
 * @description
 * @date 2021/12/9 15:05
 */
@RestController
public class VoiceUpgradeController implements VoiceUpgradeApi {

    @Resource
    private VoiceUpgradeService voiceUpgradeService;
    @JProfiler
    @Override
    public Result<Boolean> voiceUpgradeLogin(DeviceUpgradeLoginCmd cmd) {
        voiceUpgradeService.voiceUpgradeLogin(cmd);
        return ResultHelper.success();
    }

    @JProfiler
    @Override
    public Result<Boolean> voiceSendCmdRes(SendUpgradeCmdResCmd cmd) {
        voiceUpgradeService.voiceSendCmdRes(cmd);
        return ResultHelper.success();
    }

    @JProfiler
    @Override
    public Result<Boolean> voiceTypeRes(VoiceUpgradeTypeResCmd cmd) {
        voiceUpgradeService.voiceTypeRes(cmd);
        return ResultHelper.success();
    }


    @JProfiler
    @Override
    public Result<Boolean> creatTask(VoiceUpgradeCmd cmd) {
        return ResultHelper.success(voiceUpgradeService.creatTask(cmd));
    }

    @JProfiler
    @Override
    public Result<PageDTO<VoiceUpgradeCo>> configPageList(VoiceUpgradePageQuery pageQuery) {
        return ResultHelper.success(voiceUpgradeService.configPageList(pageQuery));
    }

    @JProfiler
    @Override
    public Result<PageDTO<VoiceUpgradeRecordCo>> recordPageList(VoiceUpgradeRecodePageQuery pageQuery) {
        return ResultHelper.success(voiceUpgradeService.recordPageList(pageQuery));
    }

    @JProfiler
    @Override
    public Result<Boolean> stopOrRestore(VoiceUpgradeButtonCmd cmd) {
        return ResultHelper.success(voiceUpgradeService.stopOrRestore(cmd));
    }

    @JProfiler
    @Override
    public Result<Boolean> upgradeNow(VoiceUpgradeButtonCmd cmd) {
        return ResultHelper.success(voiceUpgradeService.upgradeNow(cmd));
    }
}
