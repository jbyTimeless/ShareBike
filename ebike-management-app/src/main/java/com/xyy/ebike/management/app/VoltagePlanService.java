package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.api.clientobject.CarRestBatteryCO;
import com.xyy.ebike.management.api.clientobject.VoltagePlanCo;
import com.xyy.ebike.management.api.dto.CarRestBatteryCmd;
import com.xyy.ebike.management.api.dto.ImeiCmd;
import com.xyy.ebike.management.api.dto.VoltagePlanCmd;

import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 电压方案Service
 *
 * @author wxd
 * @date 2021-10-26 17:41
 */
public interface VoltagePlanService {
    /**
     * 新增电压方案
     *
     * @param voltagePlanCmd 入参
     * @return 出参
     */
    Integer add(VoltagePlanCmd voltagePlanCmd);

    /**
     * 更新
     *
     * @param voltagePlanCmd 参数
     * @return 更新条数
     */
    Integer update(VoltagePlanCmd voltagePlanCmd);

    /**
     * 删除
     *
     * @param id 主键ID
     * @return 删除条数
     */
    Integer delete(Long id);

    /**
     * 分页查询
     *
     * @param pageQuery 分页参数
     * @return 结果
     */
    PageDTO<VoltagePlanCo> page(PageQuery pageQuery);

    /**
     * 绑定车辆
     *
     * @param id   电压方案ID
     * @param carIds 车辆编号
     * @return 更新条数
     */
    Integer bind(Long id, @NotEmpty String[] carIds);

    /**
     * 获取车辆剩余电量
     * @param cmd
     * @return
     */
    CarRestBatteryCO getRestBattery(CarRestBatteryCmd cmd);

    /**
     * 根据id获取详情
     * @param id
     * @return
     */
    VoltagePlanCo getById(Long id);

    List<VoltagePlanCo> list(VoltagePlanCmd cmd);

    /**
     * 根据imei获取详情
     * @param imeiCmd
     * @return
     */
    VoltagePlanCo getByImei(ImeiCmd imeiCmd);
}
