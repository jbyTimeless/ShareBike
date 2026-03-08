package com.xyy.ebike.management.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2022/8/17 17:25
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PhoneTenantEntity {

    private String tenantId;

    private String tenantName;

    private String alias;

    private String password;
}
