package com.xyy.ebike.management.controller;

import com.xyy.common.utils.Assert;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.BatterySwapCabinetApi;
import com.xyy.ebike.management.api.co.*;
import com.xyy.ebike.management.api.co.CabResult;
import com.xyy.ebike.management.api.dataobject.DeviceBatterySwapCabinetDoorDO;
import com.xyy.ebike.management.api.dto.TenantCodeCmd;
import com.xyy.ebike.management.api.query.*;
import com.xyy.ebike.management.api.vo.BatterySwapCabinetRemoteResultVO;
import com.xyy.ebike.management.api.vo.BatterySwapCabinetVo;
import com.xyy.ebike.management.api.vo.CabMapVo;
import com.xyy.ebike.management.api.vo.UniSwapCabinetVo;
import com.xyy.ebike.management.app.*;
import com.xyy.ebike.management.app.netty.ChannelManager;
import com.xyy.ebike.management.common.constant.DeviceRedisKey;
import com.xyy.redis.RedisMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.util.*;


/**
 * @author JIA BOYAN
 * date 2025/07/16
 * @Description TODO
 */
@Slf4j
@RestController
public class BatterySwapCabinetController implements BatterySwapCabinetApi {

    @Autowired
    private BatterySwapCabinetService batterySwapCabinetService;

    @Autowired
    private IDeviceBatterySwapCabinetDoorService deviceBatterySwapCabinetDoorService;

    @Autowired
    private IMainboardCabinetBindService mainboardCabinetBindService;


    @Autowired
    private RedisMapper redisMapper;


    @Autowired
    @Qualifier("mainChannelManager")
    private ChannelManager mainChannelManager;

    @Autowired
    @Qualifier("backupChannelManager")
    private ChannelManager backupChannelManager;


    @Transactional(rollbackFor = Exception.class)  // 新增事务注解
    @Override
    public CabResult login(Map<String, Object> messageMap) {
        return batterySwapCabinetService.login(messageMap);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public CabResult attributeEscalation(Map<String, Object> messageMap) {
        return batterySwapCabinetService.attributeEscalation(messageMap);
    }

    @Override
    public CabResult alarmReporting(Map<String, Object> messageMap) {
        return batterySwapCabinetService.alarmReporting(messageMap);
    }

    @Override
    public CabResult remoteControlReturn(Map<String, Object> messageMap) {
        return batterySwapCabinetService.remoteControlReturn(messageMap);
    }
    @Override
    public Result<String> remoteControl(BatterySwapCabinetRemoteControlCmd cmd) {
        if(cmd == null){
            return ResultHelper.exception("参数不能为空");
        }
        String cabinetNo = cmd.getCabinetNo();
        if(cabinetNo == null){
            return ResultHelper.exception("机柜编码不能为空");
        }

        return batterySwapCabinetService.remoteControl(cmd);
    }


    @Override
    public Result<String> configQuery(ConfigQuery configQuery) {
        if(configQuery == null){
            return ResultHelper.exception("参数不能为空");
        }
        String cabinetNo = configQuery.getCabinetNo();
        if(cabinetNo == null){
            return ResultHelper.exception("机柜编码不能为空");
        }
        return batterySwapCabinetService.configQuery(configQuery);
    }


    @Override
    public Result<String> otaUpgrade(OTAUpgradeCmd otaUpgradeCmd) {

        if(otaUpgradeCmd == null){
            return ResultHelper.exception("参数不能为空");
        }
        String cabinetNo = otaUpgradeCmd.getCabinetNo();
        if(cabinetNo == null){
            return ResultHelper.exception("机柜编码不能为空");
        }
        return batterySwapCabinetService.otaUpgrade(otaUpgradeCmd);
    }

    @Override
    public Result<String> backupServerCmd(BackupServerCmd backupServerCmd) {
        if(backupServerCmd == null){
            return ResultHelper.exception("参数不能为空");
        }
        String cabinetNo = backupServerCmd.getCabinetNo();
        if(cabinetNo == null){
            return ResultHelper.exception("机柜编码不能为空");
        }
        return batterySwapCabinetService.backupServerCmd(backupServerCmd);
    }

    @Override
    public Result<PageDTO<BatterySwapCabinetVo>> pageCabinetList(CabinetPageQuery pageQuery) {
        return ResultHelper.success( batterySwapCabinetService.pageSwapCabinetList(pageQuery));
    }

    @Override
    public Result<BatterySwapCabinetVo> getByCabinetNo(CabinetNOQuery cabinetNOQuery) {
        String cabinetNo = cabinetNOQuery.getCabinetNo();
        if( cabinetNo== null || cabinetNo.trim().isEmpty()){
            return ResultHelper.exception("换电柜编码不能为空");
        }
        BatterySwapCabinetVo result=batterySwapCabinetService.getVoByCabinetNo(cabinetNo);
        if(result == null){
            return ResultHelper.exception("换电柜编码未绑定");
        }
        return ResultHelper.success(result);
    }

    @Override
    public Result<BatterySwapCabinetVo> getBatterySwapDetailByMainboardId(CabinetMainboardNoRequest cabinetMainboardNoRequest) {
        if(cabinetMainboardNoRequest.getMainboardNo() == null){
            return ResultHelper.exception("主板编码不能为空");
        }
        BatterySwapCabinetVo batterySwapDetailByMainboardId = batterySwapCabinetService.getBatterySwapDetailByMainboardId(cabinetMainboardNoRequest);
        if(batterySwapDetailByMainboardId == null){
            return ResultHelper.exception("主板不存在");
        }
        return ResultHelper.success(batterySwapDetailByMainboardId);
    }

    @Override
    public Result<List<CabinetSimpleCo>> getCabinetSimpleCo() {
        return ResultHelper.success(batterySwapCabinetService.getCabinetSimpleCo());
    }

    @Override
    public Result<PageDTO<UniSwapCabinetVo>> uniPageSwapCabinetList(CabinetUniPageQuery pageQuery) {
        PageDTO<UniSwapCabinetVo> uniSwapCabinetVoPageDTO = batterySwapCabinetService.uniPageSwapCabinetList(pageQuery);
        //TODO 处理


        return ResultHelper.success(uniSwapCabinetVoPageDTO);
    }

    @Override
    public Result<String> setSiteId(CabSiteCmd cabSiteCmd) {
        if(cabSiteCmd == null){
            return ResultHelper.exception("参数不能为空");
        }
        String mainboardNo = cabSiteCmd.getMainboardNo();

        Integer siteId = cabSiteCmd.getSiteId();
        if(mainboardNo == null){
            return ResultHelper.exception("主板编号不能为空");
        }
        if(siteId == null){
            return ResultHelper.exception("站点编号不能为空");
        }
        Boolean result =batterySwapCabinetService.setSiteId(mainboardNo, siteId);
        if(!result){
            return ResultHelper.exception("设置站点编号失败");
        }

        return ResultHelper.success("设置成功");
    }

    @Override
    public Result<List<CabMapVo>> cabMap() {

        return ResultHelper.success(batterySwapCabinetService.cabMap());
    }

    @Override
    public Result<String> setTenantCode(TenantCodeCmd tenantCodeCmd) {
        Assert.notNull(tenantCodeCmd);
        Assert.notNull(tenantCodeCmd.getMainboardNo(), null, "主板编号不能为空");
        Assert.notNull(tenantCodeCmd.getTenantCode(), null, "租户编码不能为空");
        return batterySwapCabinetService.setTenantCode(tenantCodeCmd);
    }

    // 内存中判断，不再查询数据库
    private boolean hasZeroSocBattery(String devId, Map<String, List<DeviceBatterySwapCabinetDoorDO>> devIdToDoorsMap) {
        if (devId == null || devIdToDoorsMap == null) {
            return false;
        }
        // 从缓存的Map中获取门列表
        List<DeviceBatterySwapCabinetDoorDO> doorList = devIdToDoorsMap.get(devId);
        return doorList != null && doorList.stream()
                .anyMatch(doorDO -> doorDO != null && doorDO.getBatSoc() != null && doorDO.getBatSoc() == 0);
    }


    @PostMapping("/mgt/batterySwapCabinetApi/export")
    public Result<String> export(@RequestBody CabinetPageQuery pageQuery, HttpServletResponse response) {
        batterySwapCabinetService.export(pageQuery, response);
        return ResultHelper.success();
    }



    @Override
    public Result<String> setSystemParam(SetSystemParamCmd setSystemParamCmd) {

        if(setSystemParamCmd == null){
            return ResultHelper.exception("参数不能为空");
        }
        String cabinetNo = setSystemParamCmd.getCabinetNo();
        if(cabinetNo == null){
            return ResultHelper.exception("机柜编码不能为空");
        }
        return batterySwapCabinetService.setSystemParam(setSystemParamCmd);
    }

    @Override
    public Result<List<String>> getMainDevIds() {
        return ResultHelper.success(mainChannelManager.getDevIds());
    }

    @Override
    public Result<String> getMainIpByDevId(DevIdCmd devIdCmd) {
        return ResultHelper.success(redisMapper.get(DeviceRedisKey.DEVICE_ID_CHANNEL_MAIN.format(devIdCmd.getDevId())));

    }


    @Override
    public Result<String> deleteMainMap(DevIdCmd devIdCmd) {
        String devId = devIdCmd.getDevId();
        if(!StringUtils.isEmpty(devId)){
            return mainChannelManager.deleteMapByDevId(devId);
        }else{
            return mainChannelManager.deleteAllMap();
        }
    }









    //TODO 9个备份接口
    @Override
    public Result<String> backupSetSystemParam(SetSystemParamCmd setSystemParamCmd) {

        if(setSystemParamCmd == null){
            return ResultHelper.exception("参数不能为空");
        }
        String cabinetNo = setSystemParamCmd.getCabinetNo();
        if(cabinetNo == null){
            return ResultHelper.exception("机柜编码不能为空");
        }
        return batterySwapCabinetService.backupSetSystemParam(setSystemParamCmd);
    }


    @Override
    public Result<String> bpRemoteControl(BatterySwapCabinetRemoteControlCmd batterySwapCabinetRemoteControlCmd) {
        if(batterySwapCabinetRemoteControlCmd == null){
            return ResultHelper.exception("参数不能为空");
        }
        String cabinetNo = batterySwapCabinetRemoteControlCmd.getCabinetNo();
        if(cabinetNo == null){
            return ResultHelper.exception("机柜编码不能为空");
        }
        return batterySwapCabinetService.bpRemoteControl(batterySwapCabinetRemoteControlCmd);
    }

    @Override
    public Result<String> bpConfigQuery(ConfigQuery configQuery) {
        if(configQuery == null){
            return ResultHelper.exception("参数不能为空");
        }
        String cabinetNo = configQuery.getCabinetNo();
        if(cabinetNo == null){
            return ResultHelper.exception("机柜编码不能为空");
        }
        return batterySwapCabinetService.bpConfigQuery(configQuery);
    }

    @Override
    public Result<String> backupOtaUpgrade(OTAUpgradeCmd otaUpgradeCmd) {
        if(otaUpgradeCmd == null){
            return ResultHelper.exception("参数不能为空");
        }
        String cabinetNo = otaUpgradeCmd.getCabinetNo();
        if(cabinetNo == null){
            return ResultHelper.exception("机柜编码不能为空");
        }
        return batterySwapCabinetService.backupOtaUpgrade(otaUpgradeCmd);
    }


    @Override
    public Result<String> backupAttribute(BackupAttriCmd backupAttriCmd) {
        if(backupAttriCmd == null){
            return ResultHelper.exception("参数不能为空");
        }
        String cabinetNo = backupAttriCmd.getCabinetNo();
        if(cabinetNo == null){
            return ResultHelper.exception("机柜编码不能为空");
        }
        return batterySwapCabinetService.backupAttribute(backupAttriCmd);
    }

    @Override
    public Result<String> deleteBackupMap(DevIdCmd devIdCmd) {
        String devId = devIdCmd.getDevId();
        if(!StringUtils.isEmpty(devId)){
            return backupChannelManager.deleteMapByDevId(devId);
        }else{
            return backupChannelManager.deleteAllMap();
        }
    }



    @Override
    public Result<PageDTO<BatterySwapCabinetRemoteResultVO>> remoteResultPage(RemoteResultPageQuery pageQuery) {
        return ResultHelper.success(batterySwapCabinetService.remoteResultPage(pageQuery));
    }

    @Override
    public Result<String> setMemList(MemOfListCmd memOfListCmd) {
        if(memOfListCmd == null){
            return ResultHelper.exception("参数不能为空");
        }
        List<String> devIds = memOfListCmd.getDevIds();
        if(devIds == null || devIds.isEmpty()){
            return ResultHelper.exception("设备ID不能为空");
        }
        String memberOf = memOfListCmd.getMemberOf();
        if(StringUtils.isBlank(memberOf)){
            return ResultHelper.exception("member_of不能为空");
        }
        int result = batterySwapCabinetService.setMemList(devIds,memberOf);
        return result > 0 ? ResultHelper.success("member_of设置成功，更新了"+result+"个换电柜的memberOf") : ResultHelper.exception("member_of设置失败");
    }

    @Override
    public Result<List<String>> getBackupDevIds() {
        return ResultHelper.success(backupChannelManager.getDevIds());
    }

    @Override
    public Result<String> getBackupIpByDevId(DevIdCmd devIdCmd) {
        return ResultHelper.success(redisMapper.get(DeviceRedisKey.DEVICE_ID_CHANNEL_BACKUP.format(devIdCmd.getDevId())));

    }



}

