package com.xyy.ebike.management.controller;

import com.xyy.common.constant.MsgCodeEnum;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.CarInfoApi;
import com.xyy.ebike.management.api.clientobject.CarDetailCo;
import com.xyy.ebike.management.api.clientobject.CarInfoCo;
import com.xyy.ebike.management.api.clientobject.CarResultCO;
import com.xyy.ebike.management.api.clientobject.CheckCarListInServiceIdCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.CarDetailPageQuery;
import com.xyy.ebike.management.api.query.CarListQry;
import com.xyy.ebike.management.app.CarInfoService;


import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * 车辆管理
 *
 * @author wxd
 * @date 2021-10-29 10:05:24
 */
@RestController
@Slf4j
public class CarInfoController implements CarInfoApi {

    @Resource
    private CarInfoService carInfoService;


    @JProfiler
    @Override
    public Result<Boolean> update(CarInfoListCmd cmd) {
        return ResultHelper.success(carInfoService.update(cmd));
    }

    @JProfiler
    @Override
    public Result<Integer> add(CarInfoCmd carInfoCmd) {
        return ResultHelper.success(carInfoService.add(carInfoCmd));
    }

    @JProfiler
    @Override
    public Result<Integer> batch(CarInfoCmd carInfoCmd) {
        return ResultHelper.success(carInfoService.batch(carInfoCmd));
    }

    @JProfiler
    @Override
    public Result<List<CarResultCO>> batchOnline(CarInfoListCmd cmd) {
        return ResultHelper.success(carInfoService.batchOnline(cmd));
    }

    @JProfiler
    @Override
    public Result<List<CarResultCO>> batchOffline(CarInfoListCmd cmd) {
        return ResultHelper.success(carInfoService.batchOffline(cmd));
    }

    @JProfiler
    @Override
    public Result<Integer> bind(CarBindDeviceCmd carBindDeviceCmd) {
        carInfoService.bind(carBindDeviceCmd);
        return ResultHelper.success(1);
    }

    @JProfiler
    @Override
    public Result<Integer> bindBatch(CarBindDeviceListCmd carBindDeviceListCmd) {
        carInfoService.bindBatch(carBindDeviceListCmd);
        return ResultHelper.success(1);
    }

    /**
     * 获取车辆绑定信息
     *
     * @param carBindDeviceCmd
     * @return
     */
    @JProfiler
    @Override
    public Result<CarInfoCo> getBind(CarBindDeviceCmd carBindDeviceCmd) {
        return ResultHelper.success(carInfoService.getBind(carBindDeviceCmd));
    }

    @JProfiler
    @Override
    public Result<Integer> unbind(CarBindDeviceCmd carBindDeviceCmd) {
        carInfoService.unbind(carBindDeviceCmd);
        return ResultHelper.success(1);
    }

    @JProfiler
    @Override
    public Result<PageDTO<CarDetailCo>> page(CarDetailPageQuery pageQuery) {
        return ResultHelper.success(carInfoService.page(pageQuery));
    }

    @JProfiler
    @Override
    public Result<List<CarDetailCo>> list(CarDetailCmd cmd) {
        return ResultHelper.success(carInfoService.list(cmd));
    }

    @Override
    public Result<List<CarInfoCo>> listBy(CarListQry qry) {
        return ResultHelper.success(carInfoService.listBy(qry));
    }

    @JProfiler
    @Override
    public Result<Boolean> export(CarDetailCmd carDetailCmd) {
        return ResultHelper.success(carInfoService.export(carDetailCmd));
    }

    @Override
    public Result<CarInfoCo> getCar(CarInfoCmd cmd) {
        return ResultHelper.success(carInfoService.getCar(cmd));
    }

    @Override
    public Result<List<CarInfoCo>> getListByImei(CarImeiCmd cmd) {
        return ResultHelper.success(carInfoService.getListByImei(cmd));
    }

    @JProfiler
    @Override
    public Result<Map<String, String>> getAvailableParts(CarInfoCmd cmd) {
        return ResultHelper.success(carInfoService.getAvailableParts(cmd));
    }

    @Override
    public Result<CarInfoCo> onlineCheck(CarInfoCheckCmd cmd) {
        return ResultHelper.success(carInfoService.onlineCheck(cmd));
    }

    @Override
    public Result<CarInfoCo> offlineCheck(CarInfoCheckCmd cmd) {
        return ResultHelper.success(carInfoService.offlineCheck(cmd));
    }

    @Override
    public Result<Boolean> addCarInfoRole(CarInfoListCmd cmd) {
        if(cmd.getRoleId() == null){
            throw new BizException(MsgCodeEnum.EXCEPTION,"roleId不能为空");
        }
        return ResultHelper.success(carInfoService.addCarInfoRole(cmd));
    }

    @Override
    public Result<List<CarResultCO>> changeServerAndOnline(OnlineCarInfoCmd cmd) {
        return ResultHelper.success(carInfoService.changeServerAndOnline(cmd));
    }

    @Override
    public Result<Integer> bindBatterySn(BindBatteryCmd cmd) {
        return ResultHelper.success(carInfoService.bindBatterySn(cmd));
    }

    @Override
    public Result<CarInfoCo> getCarByBatterySn(CarInfoCmd carInfoCmd){
        return ResultHelper.success(carInfoService.getCarByBatterySn(carInfoCmd));
    }

    @Override
    public Result<CarInfoCo> carPermissionCheck(CarPermissionCheckCmd cmd) {
        return ResultHelper.success(carInfoService.carPermissionCheck(cmd));
    }

    @Override
    public Result<CheckCarListInServiceIdCo> checkCarListInServiceId(CheckCarListInServiceIdCmd cmd){
        return ResultHelper.success(carInfoService.checkCarListInServiceId(cmd));
    }

    @Override
    public Result<Boolean> createRadPacketCar(RedPackageCarCmd cmd) {
        return ResultHelper.success(carInfoService.createRadPacketCar(cmd));
    }

    @Override
    public Result<Boolean> createRadPacketCars(CreateRadPacketCmd cmd) {
        return ResultHelper.success(carInfoService.createRadPacketCars(cmd));
    }

    @Override
    public Result<Boolean> updateExpirationTime(UpdateExpirationTime cmd) {
        return ResultHelper.success(carInfoService.updateExpirationTime(cmd));
    }
}
