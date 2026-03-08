package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.BillRecordApi;
import com.xyy.ebike.management.api.clientobject.BillRecordCo;
import com.xyy.ebike.management.api.dto.BillRecordAddCmd;
import com.xyy.ebike.management.api.dto.BillRecordCmd;
import com.xyy.ebike.management.api.query.BillRecordPageQuery;
import com.xyy.ebike.management.app.BillRecordService;


import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 下载任务
 *
 * @author wxd
 * @date 2021-11-01 19:41
 */
@RestController
@Slf4j
public class BillRecordController implements BillRecordApi {

    @Resource
    private BillRecordService billRecordService;


    @JProfiler
    @Override
    public Result<PageDTO<BillRecordCo>> list(BillRecordPageQuery pageQuery) {
        return ResultHelper.success(billRecordService.list(pageQuery));
    }

    @JProfiler
    @Override
    public Result<BillRecordCo> getById(BillRecordCmd cmd) {
        return ResultHelper.success(billRecordService.getById(cmd));
    }

    @Override
    public Result<BillRecordCo> addAndUpdate(BillRecordAddCmd cmd) {
        return ResultHelper.success(billRecordService.addAndUpdate(cmd));
    }
}
