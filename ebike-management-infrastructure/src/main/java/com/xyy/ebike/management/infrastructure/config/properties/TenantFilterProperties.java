package com.xyy.ebike.management.infrastructure.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 租户属性
 *
 * @@author 汪小东
 * @date 2021-11-4 14:04:44
 */
@Data
@Component
@ConfigurationProperties(prefix = "tenant")
public class TenantFilterProperties {

    /**
     * 租户字段名
     */
    private String tenantIdColumn;

    /**
     * 租户需要过滤的表名
     */
    private List<String> tableFilter;

    /**
     * 租户需要过滤的方法
     */
    private List<String> tenantFilterMethod;

    /**
     * 需要分表的表名
     */
    List<String> splitTableNames = new ArrayList<>();
    /**
     * 是否开启分表
     */
    Boolean splitTableEnable = false;

}
