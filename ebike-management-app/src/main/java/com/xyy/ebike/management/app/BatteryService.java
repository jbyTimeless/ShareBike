package com.xyy.ebike.management.app;

import com.alibaba.fastjson.JSONObject;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.co.BatteryInfoCo;
import com.xyy.ebike.management.api.co.BatteryMapCo;
import com.xyy.ebike.management.api.co.LocationCmd;
import com.xyy.ebike.management.api.co.MemberOfCmd;
import com.xyy.ebike.management.api.dataobject.DeviceBatteryDO;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.BatteryDetailPageQuery;
import com.xyy.ebike.management.api.query.BatteryInfoPageQuery;
import com.xyy.ebike.management.api.query.BatteryPageQuery;
import com.xyy.ebike.management.api.vo.BatteryDetailVo;

import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/8/30 15:51
 */
public interface BatteryService {

    /**
     * 中天回调
     * @param ztBatteryInfoCmd
     */
    void ztBatteryInfoCallback(ZtBatteryInfoCmd ztBatteryInfoCmd);

    /**
     * 中天电池订阅
     */
    void ztBatterySubscribe();


    /**
     * 分页查询电池列表
     *
     * @param queryParams 查询参数
     * @return 分页结果
     */
    PageDTO<DeviceBatteryDO> queryBatteryList(BatteryQueryParams queryParams);

    /**
     * 根据设备ID查询电池
     */
    DeviceBatteryDO findByDeviceId(String deviceId);


    /**
     * @author JIA BOYAN
     * @description: TODO 以后可能DTO转ENTITY或CO什么的，请便
     */
    PageDTO<DeviceBatteryDO> pageBatteryList(BatteryPageQuery pageQuery);

    JSONObject getBatteryData(String devId);

    IPageDTO<BatteryInfoCo> pageBatteryInfoList(BatteryInfoPageQuery batteryInfoPageQuery);

    List<BatteryMapCo> pageBatteryMapList();


    PageDTO<BatteryDetailVo> pageBatteryDetailList(BatteryDetailPageQuery batteryDetailPageQuery);

    BatteryDetailVo getBatteryDetailByDevId(String devId);

    List<BatterySimpleDTO> getBatterySimpleList();


    BatteryDetailVo getBatteryByCmd(MemberOfCmd cmd);

    List<BatteryDetailVo> getBatteryMemList(String memberOf);

    List<DeviceBatteryDO> findByDeviceIds(List<String> devIds);

    List<BatteryDetailVo> location(LocationCmd locationCmd);

    Result<String> setTenantCode(TenantCodeCmd tenantCodeCmd);

    Boolean setMem(String devId, String memberOf);

    int setMemList(List<String> devIds, String memberOf);


    double getDistance(Location newLocation, List<Location> locationHistory);

}
