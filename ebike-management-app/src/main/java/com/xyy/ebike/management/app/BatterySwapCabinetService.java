package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.co.*;
import com.xyy.ebike.management.api.dataobject.BatterySwapCabinetRemoteResultDO;
import com.xyy.ebike.management.api.dataobject.DeviceBatterySwapCabinetDO;
import com.xyy.ebike.management.api.dto.TenantCodeCmd;
import com.xyy.ebike.management.api.query.*;
import com.xyy.ebike.management.api.vo.*;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * @author JIA BOYAN
 * @date 2025/8/31
 */
public interface BatterySwapCabinetService {


    CabResult login(Map<String, Object> messageMap);

    CabResult attributeEscalation(Map<String, Object> messageMap);

    CabResult alarmReporting(Map<String, Object> messageMap);

    //远程控制结果上报
    CabResult remoteControlReturn(Map<String, Object> messageMap);

    Result<String> remoteControl(@RequestBody BatterySwapCabinetRemoteControlCmd batterySwapCabinetRemoteControlCmd);

    Result<String> configQuery(@RequestBody ConfigQuery configQuery);

    // OTA升级
    Result<String> otaUpgrade(@RequestBody OTAUpgradeCmd otaUpgradeCmd);
    //Backup server communications
    Result<String> backupServerCmd(@RequestBody BackupServerCmd backupServerCmd);


    PageDTO<BatterySwapCabinetVo> pageCabinetList(CabinetPageQuery pageQuery);

    DeviceBatterySwapCabinetDO getByCabinetNo(CabinetNOQuery cabinetNOQuery);

    BatterySwapCabinetVo getBatterySwapDetailByMainboardId(CabinetMainboardNoRequest cabinetMainboardNoRequest);

    List<CabinetSimpleCo> getCabinetSimpleCo();

    void export(CabinetPageQuery pageQuery, HttpServletResponse response);

    PageDTO<BatterySwapCabinetVo> pageSwapCabinetList(CabinetPageQuery pageQuery);

    PageDTO<UniSwapCabinetVo> uniPageSwapCabinetList(CabinetUniPageQuery pageQuery);

    Boolean setSiteId(String mainboardNo, Integer siteId);

    List<CabMapVo> cabMap();

    BatterySwapCabinetVo getVoByCabinetNo(String cabinetNo);

    Result<String> setTenantCode(TenantCodeCmd tenantCodeCmd);

    Result<String> backupAttribute(BackupAttriCmd backupAttriCmd);

    Result<String> setSystemParam(SetSystemParamCmd setSystemParamCmd);


    Result<String> backupSetSystemParam(SetSystemParamCmd setSystemParamCmd);


    Result<String> bpRemoteControl(BatterySwapCabinetRemoteControlCmd batterySwapCabinetRemoteControlCmd);

    Result<String> bpConfigQuery(ConfigQuery configQuery);

    Result<String> backupOtaUpgrade(OTAUpgradeCmd otaUpgradeCmd);

    @Async("returnCommonResultExecutor")
    void commonReturn(Map<String, Object> messageMap);


    void setOperateTime(String cabinetNo);

    PageDTO<BatterySwapCabinetRemoteResultVO> remoteResultPage(RemoteResultPageQuery pageQuery);

    int setMemList(List<String> devIds, String memberOf);

    CabResult handleBackupHeartbeat(Map<String, Object> messageMap);
}
