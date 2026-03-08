package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.CarOperationNumCo;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.query.CarOperationNumQuery;

import java.util.List;

/**
 * <p>
 * 每日运营车辆数统计表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-11
 */
public interface CarOperationNumService {

    /**
     * 新增车辆数定时任务
     * @return
     */
    void getCarNumScheduler();

    /**
     * 获取运营车辆数
     * @param query
     * @return
     */
    List<CarOperationNumCo> getListByQuery(CarOperationNumQuery query);

    /**
     * 获取当天所有记录
     * @param cmd
     * @return
     */
    List<CarOperationNumCo> getTodayList(BaseCmd cmd);
}
