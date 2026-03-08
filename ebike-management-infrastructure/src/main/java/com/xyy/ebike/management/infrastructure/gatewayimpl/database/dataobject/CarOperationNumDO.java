package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 每日运营车辆数统计表
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-11
 */
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_car_operation_num")
public class CarOperationNumDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 服务区ID
     */
    private Long serviceId;

    /**
     * 车辆数
     */
    private Integer count;


}
