package com.xyy.ebike.management.api.clientobject;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 车辆批处理结果
 *
 * @author wxd
 * @date 2021-12-15 09:51
 */
@Data
@Accessors(chain = true)
public class CarResultCO {

    private String carId;
    private boolean success;
    private String msg;
}
