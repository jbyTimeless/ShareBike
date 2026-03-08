package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 车辆设备绑定日志
 *
 * @author wxd
 * @date 2021-10-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_car_bind_device_record")
public class CarBindDeviceRecordDO extends BaseDO {

        /**
         * 主键ID
         */
        private Long id;

        /**
         * 车辆编号
         */
        private String carId;

        /**
         * 设备号
         */
        private String imei;

}