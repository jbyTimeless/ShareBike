package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.GfenceUpgradeCO;
import com.xyy.ebike.management.api.dto.GfenceUpgradeCmd;
import com.xyy.ebike.management.api.dto.GfenceUpgradeServiceIdCmd;
import com.xyy.ebike.management.api.dto.GfenceUpgradeVersionResCmd;
import com.xyy.ebike.management.api.dto.SendUpgradeCmdResCmd;

import java.util.List;

/**
 * @author ljq
 */
public interface GfenceUpgradeService {

    /**
     * 内置围栏升级 定时任务调度
     */
    void gfenceUpgradeScheduler();

    /**
     * 根据imei列表下发内置围栏更新
     * @param serviceId
     * @param imeiList
     */
    void gfenceUpgradeList(Long serviceId, List<String> imeiList);

    /**
     * 根据imei列表关闭内置围栏
     * @param imeiList
     */
    void closeGfence(List<String> imeiList);

    /**
     * 创建本地围栏解决方案
     * @param cmd
     * @return
     */
    Boolean createTask(GfenceUpgradeCmd cmd);

    void fenceSendCmdRes(SendUpgradeCmdResCmd cmd);

    void fenceVersionRes(GfenceUpgradeVersionResCmd cmd);

    void gfenceUpgradeNow(Long ServiceId);

    GfenceUpgradeCO getConfig(GfenceUpgradeServiceIdCmd cmd);

}
