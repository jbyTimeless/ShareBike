package com.xyy.ebike.management.api.clientobject;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 商家端APP视图数据权限
 *
 * @author wxd
 * @date 2021-11-22 10:30
 */
@Data
@Accessors(chain = true)
public class BusAppConfigCo{

    /**
     * 换电视图
     */
    private ChangeBatteryConfigCo changeBatteryConfigCo;

    /**
     * 挪车视图
     */
    private MoveCarConfigCo moveCarConfigCo;
}
