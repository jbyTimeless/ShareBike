package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 车辆编号序列
 *
 * @author wxd
 * @date 2021-10-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_car_increment_id")
@Accessors(chain = true)
public class CarIncrementIdDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * 车辆ID
     */
    private Long id;

    /**
     * 车辆编号
     */
    private Long carId;

}