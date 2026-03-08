package com.xyy.ebike.management.domain.query;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2023/1/12 10:35
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TenantIdImeiQuery {

    private String tenantId;

    private String imei;

}
