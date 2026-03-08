package com.xyy.ebike.management.controller;


import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.CarStatisticsApi;
import com.xyy.ebike.management.api.clientobject.CarStatisticsCo;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.query.CarStatisticsQuery;
import com.xyy.ebike.management.app.CarStatisticsService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 车辆状况统计表 前端控制器
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-14
 */
@RestController
public class CarStatisticsController implements CarStatisticsApi {

    @Resource
    private CarStatisticsService carStatisticsService;

    @JProfiler
    @Override
    public Result getCarNumScheduler(BaseCmd baseCmd) {
        carStatisticsService.getCarNumScheduler();
        return ResultHelper.success();
    }

    @JProfiler
    @Override
    public Result<List<CarStatisticsCo>> getByQuery(CarStatisticsQuery query) {
        return ResultHelper.success(carStatisticsService.getByQuery(query));
    }
}
