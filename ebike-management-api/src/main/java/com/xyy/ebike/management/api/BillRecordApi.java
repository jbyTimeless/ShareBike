package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.BillRecordCo;
import com.xyy.ebike.management.api.dto.BillRecordAddCmd;
import com.xyy.ebike.management.api.dto.BillRecordCmd;
import com.xyy.ebike.management.api.query.BillRecordPageQuery;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.Valid;

/**
 * 下载任务
 *
 * @author wxd
 * @date 2021-11-01 19:34
 */
@FeignClient(name = "ebike-management", contextId = "billRecord")
public interface BillRecordApi {

    @PostMapping("bill-record/list")
    Result<PageDTO<BillRecordCo>> list(@Valid @RequestBody BillRecordPageQuery pageQuery);

    @PostMapping("bill-record/getById")
    Result<BillRecordCo> getById(@Valid @RequestBody BillRecordCmd cmd);

    @PostMapping("bill-record/addAndUpdate")
    Result<BillRecordCo> addAndUpdate(@Valid @RequestBody BillRecordAddCmd cmd);
}
