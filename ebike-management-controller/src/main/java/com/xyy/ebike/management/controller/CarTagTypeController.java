package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.CarTagTypeApi;
import com.xyy.ebike.management.api.clientobject.CarTagTypeCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.CarTagBatchCmd;
import com.xyy.ebike.management.api.dto.CarTagTypeCmd;
import com.xyy.ebike.management.api.query.CarTagTypePageQry;
import com.xyy.ebike.management.api.query.CarTagTypeQuery;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import com.xyy.ebike.management.app.CarTagTypeService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/4/18 13:37
 */
@RestController
public class CarTagTypeController implements CarTagTypeApi {

    @Resource
    private CarTagTypeService carTagTypeService;

    @Override
    public Result<List<CarTagTypeCo>> carTagTypeList(@Validated CarTagTypeQuery carTagTypeQuery) {
        return ResultHelper.success(carTagTypeService.carTagTypeList(carTagTypeQuery));
    }

    @Override
    public Result<PageDTO<CarTagTypeCo>> carTagTypePage(@Validated CarTagTypePageQry pageQuery) {
        return ResultHelper.success(carTagTypeService.carTagTypePage(pageQuery));
    }

    @Override
    public Result<List<CarTagTypeCo>> allCarTagType(@Validated BaseCmd baseCmd){
        return ResultHelper.success(carTagTypeService.allCarTagType());
    }

    @Override
    public Result<Integer> batchEnable(@Validated CarTagBatchCmd carTagBatchEnableCmd){
        carTagTypeService.batchEnable(carTagBatchEnableCmd);
        return ResultHelper.success(1);
    }


    @Override
    public Result<Integer> update(@Validated(UpdateGroup.class) CarTagTypeCmd cmd){
        carTagTypeService.update(cmd);
        return ResultHelper.success(1);
    }


    @Override
    public Result<Integer> carTagTypeAdd(@Validated(CreateGroup.class) CarTagTypeCmd carTagTypeAddCmd) {
        carTagTypeService.carTagTypeAdd(carTagTypeAddCmd);
        return ResultHelper.success(1);
    }

//    @Override
//    public CabResult<Integer> carTagTypeSort(@Validated CarTagTypeSortCmd carTagTypeSortCmd) {
//        carTagTypeService.carTagTypeSort(carTagTypeSortCmd);
//        return ResultHelper.success(1);
//    }

    @Override
    public Result<Integer> carTagTypeDelete(@Validated(DeleteGroup.class) CarTagTypeCmd carTagTypeCmd) {
        carTagTypeService.carTagTypeDelete(carTagTypeCmd);
        return ResultHelper.success(1);
    }


    @Override
    public Result<Integer> deleteBatch(@Validated CarTagBatchCmd cmd){
        carTagTypeService.carTagTypeDeleteBatch(cmd);
        return ResultHelper.success(1);
    }
}
