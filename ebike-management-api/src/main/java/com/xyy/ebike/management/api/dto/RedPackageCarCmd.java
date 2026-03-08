package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
@Accessors(chain = true)
public class RedPackageCarCmd extends Command {

    @NotBlank
    private String imei;

    @NotBlank
    private String carId;

    @NotNull
    private Integer rewardMoney;

    @NotNull
    private LocalDateTime expirationTime;

    @NotNull
    private Long activityId;

}