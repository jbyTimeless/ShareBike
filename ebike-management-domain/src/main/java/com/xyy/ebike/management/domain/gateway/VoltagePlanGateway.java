package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.domain.entity.CarInfoEntity;
import com.xyy.ebike.management.domain.entity.VoltagePlanEntity;

import java.util.List;

/**
 * 电压方案
 *
 * @author wxd
 * @date 2021-10-26 17:58
 */
public interface VoltagePlanGateway {
    /**
     * 新增电压方案
     *
     * @param voltagePlanEntity 电压方案实体
     * @return 更新条数
     */
    Integer add(VoltagePlanEntity voltagePlanEntity);

    /**
     * 创建默认电压方案
     */
    void addDefault();

    /**
     * 更新
     *
     * @param voltagePlanEntity 参数
     * @return 更新条数
     */
    Integer update(VoltagePlanEntity voltagePlanEntity);

    /**
     * 删除
     *
     * @param id 主键ID
     * @return 删除条数
     */
    Integer delete(Long id);

    /**
     * 根据id获取电压方案信息
     * @param id
     * @return
     */
    VoltagePlanEntity getById(Long id);

    /**
     * 根据ids获取电压方案信息
     * @param ids
     * @return
     */
    List<VoltagePlanEntity> getByIds(List<Long> ids);

    /**
     * 根据type获取电压方案信息
     * @param type
     * @return
     */
    VoltagePlanEntity getByType(String type);

    /**
     * 分页查询
     *
     * @param pageQuery 分页参数
     * @return 出参
     */
    PageDTO<VoltagePlanEntity> page(PageQuery pageQuery);

    /**
     * 自定义电压方案计算电量百分比
     * @param type 电池类型
     * @param voltage 电压值 单位mv
     * @return
     */
    Integer computePercent(String type, Integer voltage);

    /**
     * 根据类型获取电压方案映射关系
     * @param type
     * @return
     */
    String getVolMapEleByRedisOrDB(String type);

    List<VoltagePlanEntity> list(VoltagePlanEntity entity);

    Boolean carChangeVoltagePlan(CarInfoEntity carInfoEntity);
}
