package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.CarStatisticsCo;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.query.CarStatisticsQuery;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/14 16:54
 */
@FeignClient(name = "ebike-management", contextId = "carStatistics")
public interface CarStatisticsApi {

    /**
     * 定时任务 获取车辆状况数据 存入数据库
     * @param baseCmd
     * @return
     */
    @PostMapping("carStatistics/scheduler")
    Result getCarNumScheduler(@RequestBody BaseCmd baseCmd);

    /**
     * 获取车辆统计
     * @param query
     * @return
     */
    @PostMapping("carStatistics/getList")
    Result<List<CarStatisticsCo>> getByQuery(@RequestBody @Validated CarStatisticsQuery query);
}
