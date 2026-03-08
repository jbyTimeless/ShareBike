package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author liu'jia'qing
 * @description
 * @date 2021/12/10 14:48
 */
@Data
public class VoiceUpgradeTypeResCmd extends Command {

    @NotBlank
    private String imei;

    @NotNull
    private Boolean upgradeSuc;

    private Integer type;
}
