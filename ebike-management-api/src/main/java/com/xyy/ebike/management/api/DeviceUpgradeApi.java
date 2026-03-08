package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.DeviceImeiVersionCo;
import com.xyy.ebike.management.api.clientobject.DeviceUpgradeListCo;
import com.xyy.ebike.management.api.clientobject.DeviceUpgradeRecordCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.DeviceExportImeiQuery;
import com.xyy.ebike.management.api.query.DeviceImeiVersionQuery;
import com.xyy.ebike.management.api.query.DeviceUpgradePageQuery;
import com.xyy.ebike.management.api.query.DeviceUpgradeRecordPageQuery;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/7 9:58
 */
@FeignClient(name = "ebike-management", contextId = "deviceUpgrade")
public interface DeviceUpgradeApi {

    /**
     * 设备登录 时，判断是否升级固件，并根据 version 判断之前的升级记录是否升级成功
     * @return
     */
    @PostMapping("deviceUpgrade/login")
    Result<Boolean> deviceUpgradeLogin(@RequestBody @Validated DeviceUpgradeLoginCmd cmd);

    /**
     * 发送 设备升级命令结果返回
     * @param cmd
     * @return
     */
    @PostMapping("deviceUpgrade/sendCmdRes")
    Result<Boolean> deviceSendCmdRes(@RequestBody @Validated SendUpgradeCmdResCmd cmd);

    /**
     * 定时任务 定时 下发升级指令
     * @return
     */
    @PostMapping("deviceUpgrade/scheduler")
    Result<Boolean> upgradeScheduler(@RequestBody @Validated DeviceUpgradeSchedulerCmd cmd);

    /**
     * 新增设备升级任务
     * @param cmd
     * @return
     */
    @PostMapping("deviceUpgrade/add")
    Result<Boolean> creat(@RequestBody @Validated DeviceUpgradeCmd cmd);

    /**
     * 查看设备版本号
     * @return
     */
    @PostMapping("deviceUpgrade/imeiVersions")
    Result<List<DeviceImeiVersionCo>> countImeiVersion(@RequestBody DeviceImeiVersionQuery query);

    /**
     * 导出当前版本的设备
     * @param query
     * @return
     */
    @PostMapping("deviceUpgrade/exportImei")
    void exportImei(@RequestBody @Validated DeviceExportImeiQuery query);

    /**
     * 分页列表
     * @param pageQuery
     * @return
     */
    @PostMapping("deviceUpgrade/config/pageList")
    Result<PageDTO<DeviceUpgradeListCo>> getPageList(@RequestBody DeviceUpgradePageQuery pageQuery);

    /**
     * 升级任务列表
     * @param pageQuery
     * @return
     */
    @PostMapping("deviceUpgrade/record/pageList")
    Result<PageDTO<DeviceUpgradeRecordCo>> getRecordPageList(@RequestBody DeviceUpgradeRecordPageQuery pageQuery);

    /**
     * 暂停升级/恢复升级
     * @param cmd
     * @return
     */
    @PostMapping("deviceUpgrade/stopOrRecoverUpgrade")
    Result<Boolean> stopOrRecoverUpgrade(@RequestBody @Validated DeviceUpgradeButtonCmd cmd);

    /**
     * 立即升级
     * @param cmd
     * @return
     */
    @PostMapping("deviceUpgrade/upgradeNow")
    Result<Boolean> upgradeNow(@RequestBody @Validated DeviceUpgradeButtonCmd cmd);
}
