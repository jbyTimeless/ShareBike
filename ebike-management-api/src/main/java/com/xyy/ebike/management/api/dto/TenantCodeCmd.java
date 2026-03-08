package com.xyy.ebike.management.api.dto;

import lombok.Data;

@Data
public class TenantCodeCmd {
    private String devId;
    private String mainboardNo;
    private String tenantCode;
}
