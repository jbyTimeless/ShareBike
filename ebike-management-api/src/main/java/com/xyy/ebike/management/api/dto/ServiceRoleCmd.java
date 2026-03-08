package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * @author liu'li'yi
 * @description
 * @date 2023/04/18 14:10
 */
@Data
public class ServiceRoleCmd extends Command {

    @NotNull
    private Long roleId;

    @NotEmpty
    private Long[] serviceIds;

}
