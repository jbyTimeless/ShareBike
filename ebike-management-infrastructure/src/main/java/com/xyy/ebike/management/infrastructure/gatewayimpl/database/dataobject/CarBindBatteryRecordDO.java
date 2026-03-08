package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 车辆设备绑定日志
 *
 * @author wxd
 * @date 2021-10-29
 */
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_car_bind_battery_record")
public class CarBindBatteryRecordDO extends BaseDO {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 车辆编号
     */
    private String carId;

    /**
     * 电池
     */
    private String batterySn;

    /**
     * 类型 0 解绑 1 绑定
     */
    private Integer type;

}