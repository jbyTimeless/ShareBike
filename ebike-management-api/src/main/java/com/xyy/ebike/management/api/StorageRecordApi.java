package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.StorageRecordCO;
import com.xyy.ebike.management.api.clientobject.StorageRecordDetailCO;
import com.xyy.ebike.management.api.dto.StorageRecordWithCodeDto;
import com.xyy.ebike.management.api.dto.StorageRecordWithOuCodeDto;
import com.xyy.ebike.management.api.query.StorageRecordDetailQuery;
import com.xyy.ebike.management.api.query.StorageRecordQuery;
import com.xyy.ebike.management.api.validation.QueryGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @Description 出入库记录
 * @Author 余孛
 * @Date 2022/4/27 19:33
 */
@FeignClient(name = "ebike-management", contextId = "storageRecord")
public interface StorageRecordApi {

    /**
     * 出入库记录分页列表
     * @param query
     * @return
     */
    @PostMapping("/storage/record/pageList")
    Result<PageDTO<StorageRecordCO>> pageList(@RequestBody StorageRecordQuery query);


    /**
     * 出入库明细分页列表
     * @param query
     * @return
     */
    @PostMapping("/storage/record/detailList")
    Result<PageDTO<StorageRecordDetailCO>> detailList(@RequestBody @Validated(QueryGroup.class) StorageRecordDetailQuery query);

    /**
     * 扫码出入库
     * @param dto
     * @return
     */
    @PostMapping("/storage/record/operateByCode")
    Result<Integer> operateByCode(@RequestBody StorageRecordWithCodeDto dto);

    /**
     * 无码批量出入库
     * @param dto
     * @return
     */
    @PostMapping("/storage/record/operateWithOutCode")
    Result<Integer> operateWithOutCode(@RequestBody StorageRecordWithOuCodeDto dto);

}
