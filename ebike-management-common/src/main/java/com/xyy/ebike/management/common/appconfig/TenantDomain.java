package com.xyy.ebike.management.common.appconfig;

import lombok.Data;

import java.io.Serializable;
import java.util.Set;

/**
 * @Description
 * @Author HU WEI
 * Date 2022/7/4 18:32
 */
@Data
public class TenantDomain implements Serializable {

    private Set<String> tenantIds;

    private String clientDomain;

    private String businessDomain;
}
