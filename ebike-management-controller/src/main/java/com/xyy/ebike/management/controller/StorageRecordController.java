package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.StorageRecordApi;
import com.xyy.ebike.management.api.clientobject.StorageRecordCO;
import com.xyy.ebike.management.api.clientobject.StorageRecordDetailCO;
import com.xyy.ebike.management.api.dto.StorageRecordWithCodeDto;
import com.xyy.ebike.management.api.dto.StorageRecordWithOuCodeDto;
import com.xyy.ebike.management.api.query.StorageRecordDetailQuery;
import com.xyy.ebike.management.api.query.StorageRecordQuery;
import com.xyy.ebike.management.app.StorageRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Description 出入库记录
 * @Author 余孛
 * @Date 2022/4/27 20:23
 */
@RestController
public class StorageRecordController implements StorageRecordApi {

    @Autowired
    private StorageRecordService storageRecordService;

    @Override
    public Result<PageDTO<StorageRecordCO>> pageList(StorageRecordQuery query) {
        return ResultHelper.success(storageRecordService.pageList(query));
    }

    @Override
    public Result<PageDTO<StorageRecordDetailCO>> detailList(StorageRecordDetailQuery query) {
        return ResultHelper.success(storageRecordService.detailList(query));
    }

    @Override
    public Result<Integer> operateByCode(StorageRecordWithCodeDto dto) {
        return ResultHelper.success(storageRecordService.operateByCode(dto));
    }

    @Override
    public Result<Integer> operateWithOutCode(StorageRecordWithOuCodeDto dto) {
        return ResultHelper.success(storageRecordService.operateWithOutCode(dto));
    }
}
