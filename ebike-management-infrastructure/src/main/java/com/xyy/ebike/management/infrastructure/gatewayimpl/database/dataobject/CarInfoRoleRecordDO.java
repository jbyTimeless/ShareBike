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
@TableName("t_management_car_info_role_record")
@Accessors(chain = true)
public class CarInfoRoleRecordDO extends BaseDO {

    private Long id;

    /**
     * 角色ID
     */
    private Long roleId;

    /**
     * 号段关联类型
     */
    private Integer type;

}