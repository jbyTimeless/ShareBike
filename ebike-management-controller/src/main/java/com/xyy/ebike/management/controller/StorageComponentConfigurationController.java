package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.StorageComponentConfigurationApi;
import com.xyy.ebike.management.api.clientobject.StorageComponentConfigurationCO;
import com.xyy.ebike.management.api.clientobject.StorageComponentNameMapCO;
import com.xyy.ebike.management.api.clientobject.StorageComponentQuantityCO;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.StorageComponentConfigurationQuery;
import com.xyy.ebike.management.app.StorageComponentConfigurationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description 配件配置
 * @Author 余孛
 * @Date 2022/4/27 16:19
 */
@RestController
public class StorageComponentConfigurationController implements StorageComponentConfigurationApi {

    @Autowired
    private StorageComponentConfigurationService componentConfigurationService;
    @Override
    public Result<Integer> save(StorageComponentConfigurationDto storageComponentConfigurationDto) {
        return ResultHelper.success(componentConfigurationService.save(storageComponentConfigurationDto));
    }

    @Override
    public Result<PageDTO<StorageComponentConfigurationCO>> pageList(StorageComponentConfigurationQuery query) {
        return ResultHelper.success(componentConfigurationService.pageList(query));
    }

    @Override
    public Result<Integer> delete(StorageComponentDelDTO delDTO) {
        componentConfigurationService.delete(delDTO.getId());
        return ResultHelper.success(1);
    }


    @Override
    public Result<List<String>> queryAllComponentNameList(StorageComponentNameDTO storageComponentNameDTO) {
        return ResultHelper.success(componentConfigurationService.queryAllComponentNameList(storageComponentNameDTO));
    }

    @Override
    public Result<List<StorageComponentNameMapCO>> queryAllComponentNameMapList(StorageComponentNameDTO storageComponentNameDTO) {
        return ResultHelper.success(componentConfigurationService.queryAllComponentNameMapList(storageComponentNameDTO));
    }



    @Override
    public Result<List<String>> queryBrandList(StorageComponentBrandDTO storageComponentBrandDTO) {
        return ResultHelper.success(componentConfigurationService.queryBrandList());
    }

    @Override
    public Result<StorageComponentQuantityCO> queryQuantity(StorageQuantityDTO storageQuantityDTO) {
        return ResultHelper.success(componentConfigurationService.queryByComponentName(storageQuantityDTO.getComponentName()));
    }


}
