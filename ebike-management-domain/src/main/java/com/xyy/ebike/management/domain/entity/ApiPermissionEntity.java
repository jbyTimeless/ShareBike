package com.xyy.ebike.management.domain.entity;

import lombok.Data;

/**
 * @author wxd
 * @date 2021-11-22 15:23
 */
@Data
public class ApiPermissionEntity {

    private Long id;

    private String name;

    private String apis;
}
