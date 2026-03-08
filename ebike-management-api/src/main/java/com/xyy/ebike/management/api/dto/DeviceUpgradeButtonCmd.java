package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/9 11:38
 */
@Data
public class DeviceUpgradeButtonCmd extends Command {

    @NotNull
    private Long id;
}
