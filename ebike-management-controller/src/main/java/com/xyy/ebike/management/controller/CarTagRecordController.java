package com.xyy.ebike.management.controller;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.CommandContext;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.CarTagRecordApi;
import com.xyy.ebike.management.api.clientobject.CarTagRecordAddCo;
import com.xyy.ebike.management.api.clientobject.CarTagRecordCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.CarTagListQuery;
import com.xyy.ebike.management.api.query.CarTagRecordPageQuery;
import com.xyy.ebike.management.app.CarTagRecordService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/5/23 17:18
 */
@RestController
public class CarTagRecordController implements CarTagRecordApi {

    @Resource
    private CarTagRecordService carTagRecordService;

    @Resource
    private ThreadPoolTaskExecutor taskExecutor;

    @Override
    public Result<PageDTO<CarTagRecordCo>> carTagRecordPage(@Validated CarTagRecordPageQuery carTagRecordPageQuery) {
        return ResultHelper.success(carTagRecordService.carTagRecordPage(carTagRecordPageQuery));
    }

    @Override
    public Result<List<CarTagRecordCo>> carTagRecordList(CarTagListQuery carTagRecordPageQuery) {
        return ResultHelper.success(carTagRecordService.carTagRecordList(carTagRecordPageQuery));
    }

    @Override
    public Result<Integer> carTagRecordDel(@Validated CarTagRecordDelCmd carTagRecordDelCmd) {
        return ResultHelper.success(carTagRecordService.carTagRecordDel(carTagRecordDelCmd));
    }

    @Override
    public Result<CarTagRecordAddCo> carTagRecordAdd(@Validated CarTagRecordAddCmd carTagRecordAddCmd) {
        return ResultHelper.success(carTagRecordService.carTagRecordAdd(carTagRecordAddCmd));
    }

    @Override
    @JProfiler
    public Result<CarTagRecordAddCo> carTagRecordAddList(@Validated CarTagRecordBatchAddCmd carTagRecordAddCmd) {
        return ResultHelper.success(carTagRecordService.carTagRecordAddList(carTagRecordAddCmd));
    }

    @Override
    @JProfiler
    public Result<CarTagRecordAddCo> carTagRecordRemoveList(@Validated CarTagRecordBatchRemoveCmd cmd) {
        return ResultHelper.success(carTagRecordService.carTagRecordRemoveList(cmd));
    }

    @Override
    public Result<CarTagRecordAddCo> carTagRecordAddCarIdTypeIdsAsync(@Validated CarTagRecordAddCarIdTypeIdsCmd carTagRecordAddCmd) {
        CommandContext context = CommandContextHolder.getCommandContext();
        taskExecutor.execute(new Runnable() {
            @JProfiler
            @Override
            public void run() {
                try {
                    CommandContextHolder.setCommandContext(context);
                    carTagRecordService.carTagRecordAddCarIdTypeIdsAsync(carTagRecordAddCmd);
                } finally {
                    CommandContextHolder.clearContext();
                }
            }
        });
        return ResultHelper.success();
    }

    @Override
    public Result<Integer> carTagRecordRemoveCarIdTypeIdsAsync(@Validated CarTagRecordAddCarIdTypeIdsCmd carTagRecordAddCmd) {
        CommandContext context = CommandContextHolder.getCommandContext();
        taskExecutor.execute(new Runnable() {
            @JProfiler
            @Override
            public void run() {
                try {
                    CommandContextHolder.setCommandContext(context);
                    carTagRecordService.carTagRecordRemoveCarIdTypeIdsAsync(carTagRecordAddCmd);
                } finally {
                    CommandContextHolder.clearContext();
                }
            }
        });
        return ResultHelper.success();
    }

    @Override
    public Result<Integer> carTagTaskClose(@Validated CarTagTaskCloseCmd carTagTaskCloseCmd) {
        return ResultHelper.success(carTagRecordService.carTagTaskClose(carTagTaskCloseCmd));
    }

}
