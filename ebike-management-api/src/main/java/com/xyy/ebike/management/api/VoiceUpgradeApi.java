package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.VoiceUpgradeCo;
import com.xyy.ebike.management.api.clientobject.VoiceUpgradeRecordCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.VoiceUpgradePageQuery;
import com.xyy.ebike.management.api.query.VoiceUpgradeRecodePageQuery;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author ljq
 */
@FeignClient(name = "ebike-management", contextId = "voiceUpgrade")
public interface VoiceUpgradeApi {

    /**
     * 设备登录 时，判断是否升级语音
     * @return
     */
    @PostMapping("voiceUpgrade/login")
    Result<Boolean> voiceUpgradeLogin(@RequestBody @Validated DeviceUpgradeLoginCmd cmd);

    /**
     * 语音升级 发送结果回调
     * @param cmd
     * @return
     */
    @PostMapping("voiceUpgrade/sendCmdRes")
    Result<Boolean> voiceSendCmdRes(@RequestBody @Validated SendUpgradeCmdResCmd cmd);

    /**
     * 语音升级 type 回调判断 与要升级的type是否一致 一致则升级成功 否则升级失败
     * @return
     */
    @PostMapping("voiceUpgrade/voiceTypeRes")
    Result<Boolean> voiceTypeRes(@RequestBody @Validated VoiceUpgradeTypeResCmd cmd);

    /**
     * 创建定制任务
     * @return
     */
    @PostMapping("voiceUpgrade/createTask")
    Result<Boolean> creatTask(@RequestBody @Validated VoiceUpgradeCmd cmd);

    /**
     * 升级配置分页列表
     * @param pageQuery
     * @return
     */
    @PostMapping("voiceUpgrade/config/pageList")
    Result<PageDTO<VoiceUpgradeCo>> configPageList(@RequestBody VoiceUpgradePageQuery pageQuery);

    /**
     * 升级记录分页列表
     * @param pageQuery
     * @return
     */
    @PostMapping("voiceUpgrade/record/pageList")
    Result<PageDTO<VoiceUpgradeRecordCo>> recordPageList(@RequestBody @Validated VoiceUpgradeRecodePageQuery pageQuery);

    /**
     * 暂停/恢复升级
     * @param cmd
     * @return
     */
    @PostMapping("voiceUpgrade/stopOrRestore")
    Result<Boolean> stopOrRestore(@RequestBody @Validated VoiceUpgradeButtonCmd cmd);

    /**
     * 立即升级
     * @param cmd
     * @return
     */
    @PostMapping("voiceUpgrade/upgradeNow")
    Result<Boolean> upgradeNow(@RequestBody @Validated VoiceUpgradeButtonCmd cmd);
}
