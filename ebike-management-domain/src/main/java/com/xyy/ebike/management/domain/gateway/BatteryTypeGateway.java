package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.BatteryTypeEntity;

import java.util.List;

/**
 * 电池型号
 *
 * @author wxd
 * @date 2021-10-27 14:20
 */
public interface BatteryTypeGateway {
    /**
     * 新增电池型号
     *
     * @param batteryTypeEntity 电池型号实体
     * @return 更新条数
     */
    Integer add(BatteryTypeEntity batteryTypeEntity);

    /**
     * 电池类型下拉列表
     * @return
     */
    List<BatteryTypeEntity> getBatteryTypeList();
}
