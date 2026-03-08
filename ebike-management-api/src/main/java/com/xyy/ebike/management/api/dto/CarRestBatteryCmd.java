package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.starter.operationlog.annotation.Imei;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/11 9:19
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CarRestBatteryCmd extends Command {

    /**
     * 设备IMEI
     */
    @NotBlank
    @Imei
    private String imei;

    /**
     * 电压 单位mv
     */
    @NotNull
    private Integer voltage;

    private Double restBattery;
}
