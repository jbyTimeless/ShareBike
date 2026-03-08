package com.xyy.ebike.management.api;


import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.co.*;
import com.xyy.ebike.management.api.dataobject.BatterySwapCabinetRemoteResultDO;
import com.xyy.ebike.management.api.dto.TenantCodeCmd;
import com.xyy.ebike.management.api.query.*;
import com.xyy.ebike.management.api.vo.BatterySwapCabinetRemoteResultVO;
import com.xyy.ebike.management.api.vo.BatterySwapCabinetVo;
import com.xyy.ebike.management.api.vo.CabMapVo;
import com.xyy.ebike.management.api.vo.UniSwapCabinetVo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
/**
 * 换电柜TCP接口
 * @description TODO
 * @author JIA BOYAN
 * @date 2025-6-20 14:02
 */
import java.util.List;
import java.util.Map;
@FeignClient(name = "ebike-management", contextId = "BatterySwapCabinetApi")
public interface BatterySwapCabinetApi {

    @PostMapping("/mgt/batterySwapCabinetApi/selectBatterySwapCabinet")
    CabResult login(Map<String, Object> messageMap);

    @PostMapping("/mgt/batterySwapCabinetApi/attributeEscalation")
    CabResult attributeEscalation(Map<String, Object> messageMap);

    @PostMapping("/mgt/batterySwapCabinetApi/alarmReporting")
    CabResult alarmReporting(Map<String, Object> messageMap);

    //远程控制结果上报
    @PostMapping("/mgt/batterySwapCabinetApi/remoteControlReturn")
    CabResult remoteControlReturn(Map<String, Object> messageMap);



    @PostMapping("/mgt/batterySwapCabinetApi/page")
    Result<PageDTO<BatterySwapCabinetVo>>pageCabinetList(@RequestBody CabinetPageQuery pageQuery);

    @PostMapping("/mgt/batterySwapCabinetApi/getByCabinetNo")
    Result<BatterySwapCabinetVo> getByCabinetNo(@RequestBody CabinetNOQuery cabinetNOQuery);

    //根据主板编号得到详情的接口
    @PostMapping("/mgt/batterySwapCabinetApi/getByMainBoardNo")
    Result<BatterySwapCabinetVo> getBatterySwapDetailByMainboardId(@RequestBody CabinetMainboardNoRequest cabinetMainboardNoRequest);

    @GetMapping("/mgt/batterySwapCabinetApi/getSimple")
    Result<List<CabinetSimpleCo>> getCabinetSimpleCo();

    @PostMapping("/mgt/batterySwapCabinetApi/pageUni")
    Result<PageDTO<UniSwapCabinetVo>> uniPageSwapCabinetList(@RequestBody CabinetUniPageQuery pageQuery);

    @PostMapping("/mgt/batterySwapCabinetApi/setSiteId")
    Result<String> setSiteId(@RequestBody CabSiteCmd cabSiteCmd);

    @GetMapping("/mgt/batterySwapCabinetApi/cabMap")
    Result<List<CabMapVo>> cabMap();

    @PostMapping("/mgt/batterySwapCabinetApi/setTenantCode")
    Result<String> setTenantCode(@RequestBody TenantCodeCmd tenantCodeCmd);




    //TODO 控制下发接口

    //TODO 7个主业务接口

    @PostMapping("/mgt/batterySwapCabinetApi/main/remoteControl")
    Result<String> remoteControl(@RequestBody BatterySwapCabinetRemoteControlCmd batterySwapCabinetRemoteControlCmd);

    @PostMapping("/mgt/batterySwapCabinetApi/main/configQuery")
    Result<String> configQuery(@RequestBody ConfigQuery configQuery);

    // OTA升级
    @PostMapping("/mgt/batterySwapCabinetApi/main/otaUpgrade")
    Result<String> otaUpgrade(@RequestBody OTAUpgradeCmd otaUpgradeCmd);

    @PostMapping("/mgt/batterySwapCabinetApi/main/setSystemParam")
    Result<String> setSystemParam(@RequestBody SetSystemParamCmd setSystemParamCmd);

    //查询当前tcp服务长连接的设备id
    @PostMapping("/mgt/main/devIds")
    Result<List<String>> getMainDevIds();

    //从redis查询设备id长连接的ip地址
    @PostMapping("/mgt/main/devId/ip")
    Result<String> getMainIpByDevId(@RequestBody DevIdCmd devIdCmd);

    @PostMapping("/mgt/main/deleteMap")
    Result<String> deleteMainMap(@RequestBody DevIdCmd devIdCmd);





    //TODO 9个备份接口
    @PostMapping("/mgt/batterySwapCabinetApi/backup/setSystemParam")
    Result<String> backupSetSystemParam(@RequestBody SetSystemParamCmd setSystemParamCmd);
    //Backup server communications
    @PostMapping("/mgt/batterySwapCabinetApi/backup/backupServer")
    Result<String> backupServerCmd(@RequestBody BackupServerCmd backupServerCmd);

    @PostMapping("/mgt/batterySwapCabinetApi/backup/backupAttribute")
    Result<String> backupAttribute(@RequestBody BackupAttriCmd backupAttriCmd);

    @PostMapping("/mgt/batterySwapCabinetApi/backup/remoteControl")
    Result<String> bpRemoteControl(@RequestBody BatterySwapCabinetRemoteControlCmd batterySwapCabinetRemoteControlCmd);

    @PostMapping("/mgt/batterySwapCabinetApi/backup/configQuery")
    Result<String> bpConfigQuery(@RequestBody ConfigQuery configQuery);

    // OTA升级
    @PostMapping("/mgt/batterySwapCabinetApi/backup/otaUpgrade")
    Result<String> backupOtaUpgrade(@RequestBody OTAUpgradeCmd otaUpgradeCmd);

    //查询当前tcp服务长连接的设备id
    @PostMapping("/mgt/backup/devIds")
    Result<List<String>> getBackupDevIds();

    //从redis查询设备id长连接的ip地址
    @PostMapping("/mgt/backup/devId/ip")
    Result<String> getBackupIpByDevId(@RequestBody DevIdCmd devIdCmd);

    @PostMapping("/mgt/backup/deleteMap")
    Result<String> deleteBackupMap(@RequestBody DevIdCmd devIdCmd);


    @PostMapping("/mgt/batterySwapCabinetApi/result/page")
    Result<PageDTO<BatterySwapCabinetRemoteResultVO>>remoteResultPage(@RequestBody RemoteResultPageQuery pageQuery);


    //TODO 批量插入memberOf
    @PostMapping("/mgt/batterySwapCabinetApi/setMemList")
    Result<String> setMemList(@RequestBody MemOfListCmd memOfListCmd);
}
