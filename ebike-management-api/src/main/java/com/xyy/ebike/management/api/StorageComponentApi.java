package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.StorageComponentCO;
import com.xyy.ebike.management.api.clientobject.StorageComponentAppCO;
import com.xyy.ebike.management.api.clientobject.StorageImportExcelCO;
import com.xyy.ebike.management.api.dto.StorageComponentDto;
import com.xyy.ebike.management.api.dto.StorageComponentEditDto;
import com.xyy.ebike.management.api.query.StorageComponentNoQuery;
import com.xyy.ebike.management.api.query.StorageComponentQuery;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @Description 配件信息
 * @Author 余孛
 * @Date 2022/4/27 17:44
 */
@FeignClient(name = "ebike-management", contextId = "storageComponent")
public interface StorageComponentApi {

    /**
     * 平台端有编码配件批量入库
     * @param storageComponentDto
     * @return
     */
    @PostMapping("/storage/component/addComponentList/importExcel")
    Result<StorageImportExcelCO> importExcel(@RequestBody @Validated(CreateGroup.class) StorageComponentDto storageComponentDto);


    /**
     * 平台端有编码配件Rfid批量入库
     * @param storageComponentDto
     * @return
     */
    @PostMapping("/storage/component/addComponentList/importRfidExcel")
    Result<StorageImportExcelCO> importRfidExcel(@RequestBody @Validated(CreateGroup.class) StorageComponentDto storageComponentDto);


    /**
     * 平台端无编码配件入库
     * @param storageComponentDto
     * @return
     */
    @PostMapping("/storage/component/addWithOutNo")
    Result<StorageImportExcelCO> add(@RequestBody @Validated(CreateGroup.class) StorageComponentDto storageComponentDto);

    /**
     * 配件下面的电池库存库存分页列表
     * @param query
     * @return
     */
    @PostMapping("/storage/component/pageList")
    Result<PageDTO<StorageComponentCO>> pageList(@RequestBody @Validated(QueryGroup.class) StorageComponentQuery query);


    /**
     * 编辑配件编号
     * @param storageComponentEditDto
     * @return
     */
    @PostMapping("/storage/component/edit")
    Result<Integer> edit(@RequestBody @Validated(UpdateGroup.class) StorageComponentEditDto storageComponentEditDto);

    /**
     * 根据配件编号查询配件是否存在
     * @param query
     * @return
     */
    @PostMapping("/storage/component/queryByComponentNo")
    Result<StorageComponentAppCO> queryByComponentNo(@RequestBody StorageComponentNoQuery query);
}
