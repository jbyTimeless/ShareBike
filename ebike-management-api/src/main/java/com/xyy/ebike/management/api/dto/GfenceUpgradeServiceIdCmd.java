package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/17 10:15
 */
@Data
public class GfenceUpgradeServiceIdCmd extends Command {

    @NotNull
    private Long serviceId;
}
