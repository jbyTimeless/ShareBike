package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/14 9:36
 */
@Data
public class TenantThirdAuthCmd extends Command {

    @NotNull
    private Integer thirdType;
}
