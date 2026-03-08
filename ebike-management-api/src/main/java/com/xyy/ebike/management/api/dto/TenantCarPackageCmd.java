package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 租户车辆套餐
 *
 * @author wxd
 * @date 2022-01-10 10:45
 */
@Data
public class TenantCarPackageCmd extends Command {

    private Long id;

    @NotBlank(groups = {CreateGroup.class, QueryGroup.class})
    private String tenantId;

    @NotNull(groups = {CreateGroup.class})
    private Long carPackageId;
}
