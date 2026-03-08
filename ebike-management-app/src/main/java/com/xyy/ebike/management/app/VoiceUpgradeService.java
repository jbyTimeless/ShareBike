package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.VoiceUpgradeCo;
import com.xyy.ebike.management.api.clientobject.VoiceUpgradeRecordCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.VoiceUpgradePageQuery;
import com.xyy.ebike.management.api.query.VoiceUpgradeRecodePageQuery;

import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2021/12/9 15:03
 */
public interface VoiceUpgradeService {

    /**
     * 语音升级设备登录触发时机
     * @param cmd
     */
    void voiceUpgradeLogin(DeviceUpgradeLoginCmd cmd);

    void voiceUpgradeLogin(List<DeviceCmd> cmdList);

    /**
     * 语音升级发送结果回调
     * @param cmd
     */
    void voiceSendCmdRes(SendUpgradeCmdResCmd cmd);

    void voiceSendCmdRes(List<SendUpgradeCmdResCmd> cmd);

    /**
     * 语音升级 定时任务
     */
    void voiceUpgradeScheduler();

    /**
     * 创建定制任务
     * @param cmd
     * @return
     */
    Boolean creatTask(VoiceUpgradeCmd cmd);

    /**
     * 语音升级 升级结果回调
     * @param cmd
     */
    void voiceTypeRes(VoiceUpgradeTypeResCmd cmd);

    /**
     * 配置分页列表
     * @param pageQuery
     * @return
     */
    PageDTO<VoiceUpgradeCo> configPageList(VoiceUpgradePageQuery pageQuery);

    /**
     * 升级记录分页列表
     * @param pageQuery
     * @return
     */
    PageDTO<VoiceUpgradeRecordCo> recordPageList(VoiceUpgradeRecodePageQuery pageQuery);

    /**
     * 暂停/恢复升级
     * @param cmd
     * @return
     */
    Boolean stopOrRestore(VoiceUpgradeButtonCmd cmd);

    /**
     * 立即升级
     * @param cmd
     * @return
     */
    Boolean upgradeNow(VoiceUpgradeButtonCmd cmd);
}
