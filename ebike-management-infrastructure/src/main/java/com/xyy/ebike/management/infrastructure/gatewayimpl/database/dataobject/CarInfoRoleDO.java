package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 车辆角色关联表
 *
 * @author wxd
 * @date 2021-11-09
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_car_info_role")
@Accessors(chain = true)
public class CarInfoRoleDO extends BaseDO {

    private Long id;
    /**
     * 车辆编号
     */
    private String carId;

    /**
     * 角色ID
     */
    private Long roleId;

}