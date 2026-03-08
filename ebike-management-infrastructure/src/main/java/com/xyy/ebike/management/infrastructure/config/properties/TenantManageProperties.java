package com.xyy.ebike.management.infrastructure.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/17/10:38
 * @Description: des
 */
@Data
@Component
@ConfigurationProperties(prefix = "xyy.tenant-manage")
public class TenantManageProperties {

    private String domain;

    private String clickPath;

    private String detailPath;

    private String pagePath;
}
