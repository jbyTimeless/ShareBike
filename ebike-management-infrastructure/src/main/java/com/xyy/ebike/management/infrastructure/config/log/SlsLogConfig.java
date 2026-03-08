package com.xyy.ebike.management.infrastructure.config.log;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * SLS日志配置类
 *
 * @author wxd
 * @date 2021-11-30 10:49
 */
@Data
@Component
@ConfigurationProperties(prefix = "aliyun.sls")
public class SlsLogConfig {

    private String accessId;
    private String accessKey;
    private String endpoint;
    private String projectName;
    private String logstoreName;

}
