package com.xyy.ebike.management.controller;


import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.StationLetterRecordApi;
import com.xyy.ebike.management.api.clientobject.StationLetterCo;
import com.xyy.ebike.management.api.clientobject.StationLetterDetailCo;
import com.xyy.ebike.management.api.dto.StationLetterCmd;
import com.xyy.ebike.management.api.query.StationLetterQuery;
import com.xyy.ebike.management.app.StationLetterRecordService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 站内信模板表 前端控制器
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-21
 */
@RestController
public class StationLetterRecordController implements StationLetterRecordApi {

    @Resource
    private StationLetterRecordService stationLetterRecordService;

    @JProfiler
    @Override
    public Result<PageDTO<StationLetterCo>> pageList(StationLetterQuery query) {
        return ResultHelper.success(stationLetterRecordService.pageList(query));
    }

    @JProfiler
    @Override
    public Result<StationLetterDetailCo> getById(StationLetterCmd cmd) {
        return ResultHelper.success(stationLetterRecordService.getById(cmd.getId()));
    }
}
