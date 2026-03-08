package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.GfenceUpgradeCO;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.GfenceUpgradeCmd;
import com.xyy.ebike.management.api.dto.GfenceUpgradeServiceIdCmd;
import com.xyy.ebike.management.api.dto.GfenceUpgradeVersionResCmd;
import com.xyy.ebike.management.api.dto.SendUpgradeCmdResCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author ljq
 */
@FeignClient(name = "ebike-management", contextId = "gfenceUpgrade")
public interface GfenceUpgradeApi {

    /**
     * 创建任务、立即升级
     * @param cmd
     * @return
     */
    @PostMapping("gfenceUpgrade/creatTask")
    Result<Boolean> createTask(@RequestBody @Validated GfenceUpgradeCmd cmd);

    /**
     * 立即更新
     * @param cmd
     */
    @PostMapping("gfenceUpgrade/updateNow")
    void gfenceUpgradeNow(@RequestBody @Validated GfenceUpgradeServiceIdCmd cmd);

    /**
     * 获取内置围栏配置
     * @param cmd
     * @return
     */
    @PostMapping("gfenceUpgrade/getConfig")
    Result<GfenceUpgradeCO> getConfig(@RequestBody @Validated GfenceUpgradeServiceIdCmd cmd);


    /**
     * 语音升级 发送结果回调
     * @param cmd
     * @return
     */
    @PostMapping("gfenceUpgrade/sendCmdRes")
    Result<Boolean> fenceSendCmdRes(@RequestBody @Validated SendUpgradeCmdResCmd cmd);

    /**
     * 语音升级 type 回调判断 与要升级的type是否一致 一致则升级成功 否则升级失败
     * @return
     */
    @PostMapping("gfenceUpgrade/fenceVersionRes")
    Result<Boolean> fenceVersionRes(@RequestBody @Validated GfenceUpgradeVersionResCmd cmd);
}
