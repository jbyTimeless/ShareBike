package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * 租户车辆套餐
 *
 * @author wxd
 * @date 2022-01-10 10:45
 */
@Data
public class TenantCarPackageCo{

    private Long id;

    private String tenantId;

    private Long carPackageId;
}
