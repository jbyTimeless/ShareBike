package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 电池型号
 *
 * @author wxd
 * @date 2021年10月27日13:53:35
 */
@Data
public class BatteryTypeCmd extends Command {

    private static final long serialVersionUID = 1L;

    /**
     * 电池型号
     */
    @NotBlank
    private String name;

    /**
     * 电池型号
     */
    @NotBlank
    private String voltageMapElectricity;

}