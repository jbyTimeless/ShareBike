package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author wxd
 * @date 2021-11-18 14:55
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DeviceCmd extends Command {

    /**
     * 设备IMEI
     */
    @NotBlank
    private String imei;

    /**
     * imsi号
     */
    private String imsi;

    /**
     * 设备版本
     */
    @NotNull
    private Long version;

    /**
     * 设备型号
     */
    private Integer deviceType;

}
