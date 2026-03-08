package com.xyy.ebike.management.api;

import com.alibaba.fastjson.JSONObject;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.co.*;
import com.xyy.ebike.management.api.dataobject.DeviceBatteryDO;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.BatteryDetailPageQuery;
import com.xyy.ebike.management.api.query.BatteryInfoPageQuery;
import com.xyy.ebike.management.api.query.BatteryPageQuery;

import com.xyy.ebike.management.api.query.EsPageQuery;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.vo.BatteryDetailVo;
import com.xyy.ebike.management.api.vo.DeviceBatteryWithRecordsVo;
import com.xyy.ebike.management.api.vo.EsSocHistoryVo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/8/30 15:14
 */
@FeignClient(name = "ebike-management", contextId = "battery")
public interface BatteryApi {

    /**
     * 中天电池回调
     * @param ztBatteryInfoCmd
     * @return
     */
    @PostMapping("/battery/zt/callback")
    Result<Integer> ztBatteryInfoCallback(@RequestBody ZtBatteryInfoCmd ztBatteryInfoCmd);



//    查询所有的电池（需要具备分页功能，条件：电池电量）
    @PostMapping("/mgt/battery/list")
    Result<PageDTO<DeviceBatteryDO>> listBatteries(@RequestBody BatteryQueryParams queryParams);


    /**
     * 根据设备编号ID查询电池信息（POST方式）
     */
     @PostMapping("/mgt/battery/ById")
     Result<DeviceBatteryDO> getBatteryByDeviceId(@RequestBody DeviceIdRequest deviceId);

     //@author JIABOYAN
     @PostMapping("/mgt/battery/page")
    Result<PageDTO<DeviceBatteryDO>>pageBatteryList(@RequestBody BatteryPageQuery  pageQuery);

     @GetMapping("/mgt/getBatteryData")
    Result<JSONObject> getBatteryData(@RequestParam("bat_sn") String devId);

     //TODO 982电池状态分页
    @PostMapping("/mgt/battery/status/page")
    Result<IPageDTO<BatteryInfoCo>> pageBatteryStatusList(@RequestBody BatteryInfoPageQuery batteryInfoPageQuery);


    @PostMapping("/mgt/battery/map/page")
    List<BatteryMapCo>pageBatteryMapList();



    //TODO 心跳检测get接口
    @GetMapping("/mgt/heartbeat")
    Result<String> heartbeat();



    @GetMapping("/mgt/getPubIp")
    Result<String> getPubIp();

    //新电池信息分页查询
    @PostMapping("/mgt/battery/detail/page")
    Result<PageDTO<BatteryDetailVo>> pageBatteryDetailList(@RequestBody BatteryDetailPageQuery batteryDetailPageQuery);

    //查询电池详情 包含电池SOC记录列表
    @PostMapping("/mgt/battery/detail/getBatteryInfo")
    Result<DeviceBatteryWithRecordsVo> getBatteryInfo(@RequestBody @Validated(QueryGroup.class) EsPageQuery query);

    @PostMapping("/mgt/battery/detail/getSocHistory")
    Result<List<EsSocHistoryVo>> getSocHistory(@RequestBody EsPageQuery query);

    //TODO 是否离线
    @PostMapping("/mgt/battery/getByDevId")
    Result<BatteryDetailVo> getBatteryDetailByDevId(@RequestBody DevIdCmd cmd);

    @PostMapping("/mgt/battery/getBattery")
    Result<BatteryDetailVo> getBatteryByCmd(@RequestBody MemberOfCmd cmd);

    @PostMapping("/mgt/battery/getMemList")
    Result<List<BatteryDetailVo>> getBatteryMemList(@RequestBody MemCmd cmd);

    @PostMapping("/mgt/battery/location")
    Result<List<BatteryDetailVo>> location(@RequestBody LocationCmd locationCmd);

    @PostMapping("/mgt/battery/setTenantCode")
    Result<String> setTenantCode(@RequestBody TenantCodeCmd tenantCodeCmd);

    @PostMapping("/mgt/battery/setMem")
    Result<String> setMem(@RequestBody MemberOfCmd memberOfCmd);

    @PostMapping("/mgt/battery/setMemList")
    Result<String> setMemList(@RequestBody MemOfListCmd memOfListCmd);


}
