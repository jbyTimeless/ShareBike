package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.BatteryTypeCo;
import com.xyy.ebike.management.api.dto.BatteryTypeCmd;

import java.util.List;

/**
 * 电池型号
 *
 * @author wxd
 * @date 2021-10-27 14:19
 */
public interface BatteryTypeService {
    /**
     * 新增电池型号
     * @param cmd
     * @return
     */
    Integer add(BatteryTypeCmd cmd);

    /**
     * 电池类型下拉列表
     * @return
     */
    List<BatteryTypeCo> getBatteryTypeList();
}
