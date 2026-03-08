package com.xyy.ebike.management.domain.entity;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author wxd
 * @date 2022-01-10 11:06
 */
@Data
public class TenantCarPackageEntity {
    private Long id;

    private String tenantId;

    private Long carPackageId;
}
