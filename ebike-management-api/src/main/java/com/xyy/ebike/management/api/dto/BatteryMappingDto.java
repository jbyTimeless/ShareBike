package com.xyy.ebike.management.api.dto;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * 消息模板表
 *
 * @author wxd
 * @date 2021年10月27日13:53:35
 */
@Data
public class BatteryMappingDto implements Comparable<BatteryMappingDto> {

    private static final long serialVersionUID = 1L;

    /**
     * 放电电压（v）
     */
    @NotNull
    @Min(value = 10, message = "")
    @Excel(name = "excel.batteryType.BatteryMapping.voltage")
    private BigDecimal voltage;

    /**
     * 电量百分比（%）
     */
    @NotNull
    @Max(value = 100, message = "")
    @Min(value = 0, message = "")
    @Excel(name = "excel.batteryType.BatteryMapping.electricity")
    private Integer electricity;


    @Override
    public int compareTo(BatteryMappingDto batteryMapping) {
        if (voltage.compareTo(batteryMapping.getVoltage()) == 1) {
            return 1;
        } else if (voltage.compareTo(batteryMapping.getVoltage()) == 0) {
            return 0;
        } else {
            return -1;
        }
    }
}