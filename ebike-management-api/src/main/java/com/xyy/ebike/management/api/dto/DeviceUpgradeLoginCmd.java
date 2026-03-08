package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author liu'jia'qing
 * @description
 * @date 2021/12/7 14:29
 */
@Data
public class DeviceUpgradeLoginCmd extends Command {

    @NotBlank
    private String imei;

    private Long version;
}
