package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.StorageComponentConfigurationCO;
import com.xyy.ebike.management.api.clientobject.StorageComponentNameMapCO;
import com.xyy.ebike.management.api.clientobject.StorageComponentQuantityCO;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.StorageComponentConfigurationQuery;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @Description 配件配置
 * @Author 余孛
 * @Date 2022/4/27 11:16
 */
@FeignClient(name = "ebike-management", contextId = "storageComponentConfiguration")
public interface StorageComponentConfigurationApi {


    /**
     * 新增、编辑配件配置；启用、禁用配件配置
     * @param storageComponentConfigurationDto
     * @return
     */
    @PostMapping("/storage/componentConfiguration/save")
     Result<Integer> save(@RequestBody @Validated(CreateGroup.class) StorageComponentConfigurationDto storageComponentConfigurationDto);

    /**
     * 配件配置、配件库存分页列表
     * @param query
     * @return
     */
    @PostMapping("/storage/componentConfiguration/pageList")
    Result<PageDTO<StorageComponentConfigurationCO>> pageList(@RequestBody StorageComponentConfigurationQuery query);




    /**
     * 删除配件配置
     * @param delDTO
     * @return
     */
    @PostMapping("/storage/componentConfiguration/delete")
    Result<Integer> delete(@RequestBody @Validated(DeleteGroup.class) StorageComponentDelDTO delDTO);


    /**
     * 获取所有的配件名称
     * @return
     */
    @PostMapping("/storage/componentConfiguration/queryAllComponentNameList")
    Result<List<String>> queryAllComponentNameList(@RequestBody StorageComponentNameDTO storageComponentNameDTO);


    /**
     * 获取所有的配件名称映射
     * @return
     */
    @PostMapping("/storage/componentConfiguration/queryAllComponentNameMapList")
    Result<List<StorageComponentNameMapCO>> queryAllComponentNameMapList(@RequestBody StorageComponentNameDTO storageComponentNameDTO);

    /**
     * 获取所有的品牌名称
     * @return
     */
    @PostMapping("/storage/componentConfiguration/queryBrandList")
    Result<List<String>> queryBrandList(@RequestBody StorageComponentBrandDTO storageComponentBrandDTO);

    /**
     * 查询库存量、归还量
     * @return
     */
    @PostMapping("/storage/componentConfiguration/queryQuantity")
    Result<StorageComponentQuantityCO> queryQuantity(@RequestBody @Validated(QueryGroup.class) StorageQuantityDTO storageQuantityDTO);
}
