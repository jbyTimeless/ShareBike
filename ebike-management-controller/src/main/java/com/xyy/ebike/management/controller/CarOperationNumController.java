package com.xyy.ebike.management.controller;


import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.CarOperationNumApi;
import com.xyy.ebike.management.api.clientobject.CarOperationNumCo;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.query.CarOperationNumQuery;
import com.xyy.ebike.management.app.CarOperationNumService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 每日运营车辆数统计表 前端控制器
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-11
 */
@RestController
public class CarOperationNumController implements CarOperationNumApi {

    @Resource
    private CarOperationNumService carOperationNumService;

    @JProfiler
    @Override
    public Result getCarNumScheduler(BaseCmd baseCmd) {
        carOperationNumService.getCarNumScheduler();
        return ResultHelper.success();
    }

    @JProfiler
    @Override
    public Result<List<CarOperationNumCo>> getByQuery(CarOperationNumQuery query) {
        return ResultHelper.success(carOperationNumService.getListByQuery(query));
    }

    @JProfiler
    @Override
    public Result<List<CarOperationNumCo>> getTodayList(BaseCmd cmd) {
        return ResultHelper.success(carOperationNumService.getTodayList(cmd));
    }
}
