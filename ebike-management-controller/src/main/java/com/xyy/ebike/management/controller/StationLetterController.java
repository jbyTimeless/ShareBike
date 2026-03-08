package com.xyy.ebike.management.controller;


import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.StationLetterApi;
import com.xyy.ebike.management.api.clientobject.StationLetterCo;
import com.xyy.ebike.management.api.dto.StationLetterCmd;
import com.xyy.ebike.management.api.query.StationLetterQuery;
import com.xyy.ebike.management.app.StationLetterService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 站内信模板表 前端控制器
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-18
 */
@RestController
public class StationLetterController implements StationLetterApi {

    @Resource
    private StationLetterService stationLetterService;

    @JProfiler
    @Override
    public Result<Long> create(StationLetterCmd cmd) {
        return ResultHelper.success(stationLetterService.create(cmd));
    }

    @JProfiler
    @Override
    public Result delete(StationLetterCmd cmd) {
        stationLetterService.delete(cmd.getId());
        return ResultHelper.success();
    }

    @JProfiler
    @Override
    public Result update(StationLetterCmd cmd) {
        stationLetterService.update(cmd);
        return ResultHelper.success();
    }

    @JProfiler
    @Override
    public Result<StationLetterCo> selectById(StationLetterCmd cmd) {
        return ResultHelper.success(stationLetterService.selectById(cmd.getId()));
    }

    @JProfiler
    @Override
    public Result<PageDTO<StationLetterCo>> pageList(StationLetterQuery query) {
        return ResultHelper.success(stationLetterService.pageList(query));
    }

    @JProfiler
    @Override
    public Result sendStationLetter(StationLetterCmd cmd) {
        stationLetterService.sendStationLetter(cmd);
        return ResultHelper.success();
    }
}
