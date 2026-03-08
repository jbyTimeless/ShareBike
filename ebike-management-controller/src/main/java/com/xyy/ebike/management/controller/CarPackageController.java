package com.xyy.ebike.management.controller;


import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.CarPackageApi;
import com.xyy.ebike.management.api.clientobject.CarPackageCo;
import com.xyy.ebike.management.api.dto.CarPackageCmd;
import com.xyy.ebike.management.api.query.CarPackagePageQuery;
import com.xyy.ebike.management.app.CarPackageService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 车辆套餐表 前端控制器
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-01-04
 */
@RestController
public class CarPackageController implements CarPackageApi {

    @Resource
    private CarPackageService carPackageService;

    @JProfiler
    @Override
    public Result<Boolean> add(CarPackageCmd cmd) {
        return ResultHelper.success(carPackageService.add(cmd));
    }

    @JProfiler
    @Override
    public Result<Boolean> update(CarPackageCmd cmd) {
        return ResultHelper.success(carPackageService.update(cmd));
    }

    @JProfiler
    @Override
    public Result<Boolean> delete(CarPackageCmd cmd) {
        return ResultHelper.success(carPackageService.delete(cmd));
    }

    @JProfiler
    @Override
    public Result<CarPackageCo> getById(CarPackageCmd cmd) {
        return ResultHelper.success(carPackageService.getById(cmd));
    }

    @JProfiler
    @Override
    public Result<PageDTO<CarPackageCo>> getPageList(CarPackagePageQuery pageQuery) {
        return ResultHelper.success(carPackageService.getPageList(pageQuery));
    }
}
