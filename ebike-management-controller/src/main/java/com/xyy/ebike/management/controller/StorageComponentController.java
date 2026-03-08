package com.xyy.ebike.management.controller;

import com.alibaba.fastjson.JSON;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.StorageComponentApi;
import com.xyy.ebike.management.api.clientobject.StorageComponentCO;
import com.xyy.ebike.management.api.clientobject.StorageComponentAppCO;
import com.xyy.ebike.management.api.clientobject.StorageComponentQuantityCO;
import com.xyy.ebike.management.api.clientobject.StorageImportExcelCO;
import com.xyy.ebike.management.api.dto.StorageComponentDto;
import com.xyy.ebike.management.api.dto.StorageComponentEditDto;
import com.xyy.ebike.management.api.dto.StorageRfidComponentDto;
import com.xyy.ebike.management.api.query.StorageComponentNoQuery;
import com.xyy.ebike.management.api.query.StorageComponentQuery;
import com.xyy.ebike.management.app.StorageComponentConfigurationService;
import com.xyy.ebike.management.app.StorageComponentService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.exception.BizException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description 配件信息
 * @Author 余孛
 * @Date 2022/4/27 17:45
 */
@RestController
@Slf4j
public class StorageComponentController implements StorageComponentApi {

    @Autowired
    private StorageComponentService storageComponentService;

    @Autowired
    private StorageComponentConfigurationService storageComponentConfigurationService;

    @Override
    public Result<StorageImportExcelCO> importExcel(StorageComponentDto storageComponentDto) {
        //校验是否是有编码
        StorageComponentQuantityCO storageComponentQuantityCO = storageComponentConfigurationService.queryByComponentName(storageComponentDto.getComponentName());
        log.info("importExcel storageComponentQuantityCO value is {}", JSON.toJSONString(storageComponentQuantityCO));
        if (null == storageComponentQuantityCO || storageComponentQuantityCO.getExistCode() != 1 ){
            throw new BizException(ManagementMsgCode.CHOOSE_CODE_ERROR);
        }
        if (CollectionUtils.isEmpty(storageComponentDto.getComponentNoList())){
            throw new BizException(ManagementMsgCode.EXCEL_NUM_CANNOT_NULL);
        }
        return ResultHelper.success(storageComponentService.add(storageComponentDto,storageComponentQuantityCO.getId()));
    }

    /**
     * 导入RFID编码
     * @param storageComponentDto
     * @return
     */
    @Override
    public Result<StorageImportExcelCO> importRfidExcel(StorageComponentDto storageComponentDto) {
        //校验是否是有编码
        StorageComponentQuantityCO storageComponentQuantityCO = storageComponentConfigurationService.queryByComponentName(storageComponentDto.getComponentName());
        log.info("importRfidExcel storageComponentQuantityCO value is {}", JSON.toJSONString(storageComponentQuantityCO));
        if (null == storageComponentQuantityCO || storageComponentQuantityCO.getExistCode() != 1 ){
            throw new BizException(ManagementMsgCode.CHOOSE_CODE_ERROR);
        }
        List<StorageRfidComponentDto> rfidComponentDtoList = storageComponentDto.getRfidComponentDtoList();
        if (CollectionUtils.isEmpty(rfidComponentDtoList)){
            throw new BizException(ManagementMsgCode.EXCEL_NUM_CANNOT_NULL);
        }
        return ResultHelper.success(storageComponentService.addRfid(storageComponentDto,storageComponentQuantityCO.getId()));
    }

    @Override
    public Result<StorageImportExcelCO> add(StorageComponentDto storageComponentDto) {
        //校验是否是无编码
        StorageComponentQuantityCO storageComponentQuantityCO = storageComponentConfigurationService.queryByComponentName(storageComponentDto.getComponentName());
        log.info("add storageComponentQuantityCO value is {}", JSON.toJSONString(storageComponentQuantityCO));
        if (null == storageComponentQuantityCO || storageComponentQuantityCO.getExistCode() != 0 ){
            throw new BizException(ManagementMsgCode.CHOOSE_NO_CODE_ERROR);
        }
        return ResultHelper.success(storageComponentService.add(storageComponentDto,storageComponentQuantityCO.getId()));
    }

    @Override
    public Result<PageDTO<StorageComponentCO>> pageList(StorageComponentQuery query) {
        return ResultHelper.success(storageComponentService.pageList(query));
    }

    @Override
    public Result<Integer> edit(StorageComponentEditDto storageComponentEditDto) {
        return ResultHelper.success(storageComponentService.edit(storageComponentEditDto));
    }

    @Override
    public Result<StorageComponentAppCO> queryByComponentNo(StorageComponentNoQuery query) {
        return ResultHelper.success(storageComponentService.queryByComponentNo(query));
    }
}
