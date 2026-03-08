package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.CarDetailCo;
import com.xyy.ebike.management.api.clientobject.CarInfoCo;
import com.xyy.ebike.management.api.clientobject.CarResultCO;
import com.xyy.ebike.management.api.clientobject.CheckCarListInServiceIdCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.CarDetailPageQuery;
import com.xyy.ebike.management.api.query.CarListQry;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

/**
 * 车辆信息外部访问接口
 *
 * @author wxd
 * @date 2021-10-26 17:43
 */
@FeignClient(name = "ebike-management", contextId = "carInfo")
public interface CarInfoApi {
    /**
     * 批量修改
     *
     * @param cmd 入参
     * @return 更新条数
     */
    @PostMapping(value = "car-info/upload")
    Result<Boolean> update(@RequestBody CarInfoListCmd cmd);

    /**
     * 新增车辆
     *
     * @param carInfoCmd 参数
     * @return 更新条数
     */
    @PostMapping("car-info/add")
    @Deprecated
    Result<Integer> add(@RequestBody CarInfoCmd carInfoCmd);


    /**
     * 快速生成
     *
     * @param carInfoCmd 入参
     * @return 更新条数
     */
    @PostMapping("car-info/batch")
    Result<Integer> batch(@RequestBody @Validated CarInfoCmd carInfoCmd);

    /**
     * 批量上架
     *
     * @param cmd 文件
     * @return 更新条数
     */
    @PostMapping(value = "car-info/batch-online")
    Result<List<CarResultCO>> batchOnline(@RequestBody @Validated(UpdateGroup.class) CarInfoListCmd cmd);

    /**
     * 批量下架
     *
     * @param cmd 文件
     * @return 更新条数
     */
    @PostMapping(value = "car-info/batch-offline")
    Result<List<CarResultCO>> batchOffline(@RequestBody @Validated CarInfoListCmd cmd);

    /**
     * 绑定设备
     *
     * @param carBindDeviceCmd 入参
     * @return 出参
     */
    @PostMapping("car-info/bind")
    Result<Integer> bind(@Validated @RequestBody CarBindDeviceCmd carBindDeviceCmd);

    /**
     * 绑定设备-批量
     *
     * @param carBindDeviceListCmd 入参
     * @return 出参
     */
    @PostMapping("car-info/bind-batch")
    Result<Integer> bindBatch(@Validated @RequestBody CarBindDeviceListCmd carBindDeviceListCmd);

    /**
     * 获取车辆绑定信息
     *
     * @param carBindDeviceCmd
     * @return
     */
    @PostMapping("car-info/getBind")
    public Result<CarInfoCo> getBind(@RequestBody CarBindDeviceCmd carBindDeviceCmd);

    /**
     * 解绑设备
     *
     * @param carBindDeviceCmd 入参
     * @return 出参
     */
    @PostMapping("car-info/unbind")
    Result<Integer> unbind(@Valid @RequestBody CarBindDeviceCmd carBindDeviceCmd);


    /**
     * 查询车辆列表
     *
     * @param pageQuery 分页参数
     * @return 出参
     */
    @PostMapping("car-info/page")
    Result<PageDTO<CarDetailCo>> page(@RequestBody CarDetailPageQuery pageQuery);

    /**
     * 查询车辆列表
     *
     * @param cmd 查询参数
     * @return 出参
     */
    @PostMapping("car-info/list")
    Result<List<CarDetailCo>> list(@RequestBody CarDetailCmd cmd);

    /**
     * 根据carId或imei列表查询车辆列表
     *
     * @param qry
     * @return
     */
    @PostMapping("car-info/listBy")
    Result<List<CarInfoCo>> listBy(@RequestBody CarListQry qry);

    /**
     * 发送下载请求
     *
     * @param carDetailCmd 条件参数
     * @return 返回
     */
    @PostMapping("car-info/export")
    Result<Boolean> export(@RequestBody CarDetailCmd carDetailCmd);

    /**
     * 获取车辆详情
     *
     * @param cmd
     * @return
     */
    @PostMapping("car-info/detail")
    Result<CarInfoCo> getCar(@RequestBody @Validated(QueryGroup.class) CarInfoCmd cmd);

    /**
     * 获取车辆详情-根据imei批量获取
     *
     * @param cmd
     * @return
     */
    @PostMapping("car-info/getListByImei")
    Result<List<CarInfoCo>> getListByImei(@RequestBody @Validated CarImeiCmd cmd);

    /**
     * 获取车辆可用配件
     *
     * @param cmd
     * @return
     */
    @PostMapping("car-info/availableParts")
    Result<Map<String, String>> getAvailableParts(@RequestBody @Validated(QueryGroup.class) CarInfoCmd cmd);

    /**
     * 车辆上架校验
     *
     * @param cmd
     * @return 车辆信息
     */
    @PostMapping(value = "car-info/online-check")
    Result<CarInfoCo> onlineCheck(@RequestBody @Validated CarInfoCheckCmd cmd);

    /**
     * 车辆下架校验
     *
     * @param cmd
     * @return 更新条数
     */
    @PostMapping(value = "car-info/offline-check")
    Result<CarInfoCo> offlineCheck(@RequestBody @Validated CarInfoCheckCmd cmd);


    /**
     * 角色绑定车辆
     *
     * @param cmd 入参
     * @return
     */
    @PostMapping("car-info/addCarInfoRole")
    Result<Boolean> addCarInfoRole(@RequestBody CarInfoListCmd cmd);

    /**
     * 批量切車並上架
     *
     * @param cmd 文件
     * @return 更新条数
     */
    @PostMapping(value = "car-info/changeServerAndOnline")
    Result<List<CarResultCO>> changeServerAndOnline(@RequestBody @Validated OnlineCarInfoCmd cmd);

    /**
     * 绑定电池sn
     *
     * @param cmd
     * @return
     */
    @PostMapping(value = "car-info/bindBatterySn")
    Result<Integer> bindBatterySn(@RequestBody @Validated BindBatteryCmd cmd);

    /**
     * 根据电池编号获取车辆信息
     *
     * @param carInfoCmd
     * @return
     */
    @PostMapping(value = "car-info/getCarByBatterySn")
    Result<CarInfoCo> getCarByBatterySn(@RequestBody CarInfoCmd carInfoCmd);

    /**
     * 车辆权限判断, 如果车辆不属于当前服务区， 抛出异常
     *
     * @param cmd
     * @return
     */
    @PostMapping("car-info/carPermissionCheck")
    Result<CarInfoCo> carPermissionCheck(@RequestBody @Validated CarPermissionCheckCmd cmd);

    @PostMapping("car-info/checkCarListInServiceId")
    Result<CheckCarListInServiceIdCo> checkCarListInServiceId(@RequestBody @Validated CheckCarListInServiceIdCmd cmd);

    @PostMapping("car-info/createRadPacketCar")
    Result<Boolean> createRadPacketCar(@RequestBody @Validated RedPackageCarCmd cmd);

    @PostMapping("car-info/createRadPacketCars")
    Result<Boolean> createRadPacketCars(@RequestBody @Validated CreateRadPacketCmd cmd);

    @PostMapping("car-info/updateExpirationTime")
    Result<Boolean> updateExpirationTime(@RequestBody @Validated UpdateExpirationTime cmd);

}
