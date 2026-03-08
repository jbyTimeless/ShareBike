package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;


import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 换电视图电压方案与角色的关系
 *
 * @author wxd
 * @date 2021-11-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("t_management_voltage_plan_role")
public class VoltagePlanRoleDO extends BaseDO {

    private Long id;
    /**
     * 电压方案ID
     */
    private Long voltagePlanId;

    /**
     * 角色ID
     */
    private Long roleId;


}