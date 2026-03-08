package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.CarOperationNumCo;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.query.CarOperationNumQuery;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * 运营大屏
 * @author liu'li'yi
 * @description
 * @date 2022/2/14 9:20
 */
@FeignClient(name = "ebike-management", contextId = "carOperationNum")
public interface CarOperationNumApi {

    /**
     * 定时任务 获取车辆数存入数据库
     * @param baseCmd
     * @return
     */
    @PostMapping("carOperationNum/scheduler")
    Result getCarNumScheduler(@RequestBody BaseCmd baseCmd);

    /**
     * 获取车辆统计
     * @param query
     * @return
     */
    @PostMapping("carOperationNum/getList")
    Result<List<CarOperationNumCo>> getByQuery(@RequestBody @Validated CarOperationNumQuery query);

    /**
     * 今日车辆数
     * @param cmd
     * @return
     */
    @PostMapping("carOperationNum/getTodayList")
    Result<List<CarOperationNumCo>> getTodayList(@RequestBody BaseCmd cmd);
}
