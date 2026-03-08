package com.xyy.ebike.management.domain.entity;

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
public class CarResultEntity {

    private String carId;
    private String imei;
    private Boolean success;
    private String msg;
}
