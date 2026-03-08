package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.DeviceImeiVersionCo;
import com.xyy.ebike.management.api.clientobject.DeviceUpgradeListCo;
import com.xyy.ebike.management.api.clientobject.DeviceUpgradeRecordCo;
import com.xyy.ebike.management.api.dto.*;

import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.DeviceImeiVersionQuery;
import com.xyy.ebike.management.api.query.DeviceUpgradePageQuery;
import com.xyy.ebike.management.api.query.DeviceUpgradeRecordPageQuery;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * <p>
 * 设备固件升级配置 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-07
 */
public interface DeviceUpgradeService {

    /**
     * 登录包 设备固件升级时机 设备升级完成回调
     * @param cmd
     */
    void deviceUpgradeLogin(DeviceUpgradeLoginCmd cmd);

    void deviceUpgradeLogin(List<DeviceCmd> cmdList);

    /**
     * 设备固件升级 定时任务
     */
    void upgradeScheduler();
    /**
     * 创建任务
     * @param cmd
     * @return
     */
    Boolean creatTask(DeviceUpgradeCmd cmd);

    /**
     * 设备版本号
     * @return
     */
    List<DeviceImeiVersionCo> countImeiVersion(DeviceImeiVersionQuery query);

    /**
     * 根据版本号下载imei
     * @param deviceVersion
     */
    void exportImei(String deviceVersion, HttpServletResponse response);

    /**
     * 分页列表
     * @param pageQuery
     * @return
     */
    PageDTO<DeviceUpgradeListCo> getPageList(DeviceUpgradePageQuery pageQuery);

    /**
     * 任务升级分页列表
     * @param pageQuery
     * @return
     */
    PageDTO<DeviceUpgradeRecordCo> getRecordPageList(DeviceUpgradeRecordPageQuery pageQuery);

    void deviceSendCmdRes(SendUpgradeCmdResCmd cmd);

    void deviceSendCmdRes(List<SendUpgradeCmdResCmd> cmdList);

    /**
     * 暂停升级/恢复升级
     * @param cmd
     * @return
     */
    Boolean stopOrRecoverUpgrade(DeviceUpgradeButtonCmd cmd);

    /**
     * 立即升级
     * @param cmd
     * @return
     */
    Boolean upgradeNow(DeviceUpgradeButtonCmd cmd);
}
