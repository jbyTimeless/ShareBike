package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2021/12/14 17:11
 */
@Data
public class GfenceUpgradeVersionResCmd extends Command {

    @NotBlank
    private String imei;

    @NotNull
    private Long fenceVersion;

    @NotNull
    private Integer izFenceEnable;
}
