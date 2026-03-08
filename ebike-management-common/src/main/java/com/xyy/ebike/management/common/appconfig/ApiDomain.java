package com.xyy.ebike.management.common.appconfig;

import lombok.Data;

import java.io.Serializable;

/**
 * @Description
 * @Author HU WEI
 * Date 2022/7/4 16:59
 */
@Data
public class ApiDomain implements Serializable {

    private String tenantId;

    private String clientDomain;

    private String businessDomain;

    public ApiDomain() {
    }

    public ApiDomain(String tenantId, String clientDomain, String businessDomain) {
        this.tenantId = tenantId;
        this.clientDomain = clientDomain;
        this.businessDomain = businessDomain;
    }


}
