package com.xyy.ebike.management.common.config;

import lombok.Data;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2022/8/31 16:53
 */
@Data
public class MapServiceConfig {

    /**
     * map-service URL :  http://map-service.prod.svc.cluster.local:8080
     */
    private String url;

    /**
     * 系统秘钥
     */
    private String secret;
}
