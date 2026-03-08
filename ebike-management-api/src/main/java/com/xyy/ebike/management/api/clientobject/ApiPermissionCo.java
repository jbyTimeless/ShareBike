package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

import java.util.List;

/**
 * @author wxd
 * @date 2021-11-22 15:23
 */
@Data
public class ApiPermissionCo {

    private Long id;

    private String name;

    private String apis;
}
