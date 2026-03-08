package com.xyy.ebike.management.domain.query;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2023/1/12 20:09
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TenantIdJobIdQuery {

    private String tenantId;

    private String jobId;

}
