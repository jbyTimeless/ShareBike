package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 车辆套餐表
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-01-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_car_package")
public class CarPackageDO extends BaseDO2 {

    private static final long serialVersionUID = 1L;

    /**
     * 车辆套餐ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 套餐名称
     */
    private String name;

    /**
     * 车辆数量
     */
    private Integer carNumber;


}
