package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 消息模板表
 *
 * @author wxd
 * @date 2021年10月27日13:53:35
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_battery_type")
public class BatteryTypeDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * 电池类型ID
     */
    private Long id;


    /**
     * 电池型号
     */
    private String name;

    /**
     * 电压电量映射
     */
    private String voltageMapElectricity;

}