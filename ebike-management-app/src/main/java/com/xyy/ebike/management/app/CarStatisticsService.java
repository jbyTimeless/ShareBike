package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.CarStatisticsCo;
import com.xyy.ebike.management.api.query.CarStatisticsQuery;

import java.util.List;

/**
 * <p>
 * 车辆状况统计表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-14
 */
public interface CarStatisticsService {

    /**
     * 定时任务
     */
    void getCarNumScheduler();

    /**
     * 获取折线图数据
     * @param query
     * @return
     */
    List<CarStatisticsCo> getByQuery(CarStatisticsQuery query);

}
