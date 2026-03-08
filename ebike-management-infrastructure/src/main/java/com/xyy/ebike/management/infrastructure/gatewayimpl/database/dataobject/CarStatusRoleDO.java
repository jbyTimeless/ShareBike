package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 挪车视图车辆状态与角色的关系
 *
 * @author wxd
 * @date 2021-11-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("t_management_car_status_role")
public class CarStatusRoleDO extends BaseDO {

    private Long id;
    /**
     * 车辆状态
     */
    private Integer carStatus;

    /**
     * 角色ID
     */
    private Long roleId;

}