package com.xyy.ebike.management.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

/**
 * @author JIA BOYAN
 * @date 2025/8/4
 * @description: 改成nacos配置
 */
@Configuration
@ConfigurationProperties(prefix = "ip-mapping")
@Data
@RefreshScope
public class IpMappingConfig {
    private Map<String, String> forwardMap = new HashMap<>();

    public String getForwardServer(String ip) {
        return forwardMap.get(ip);
    }

}