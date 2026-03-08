package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.jpush.strategy.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/29 20:04
 */
@Data
@Component
@ConfigurationProperties(prefix = "xyy.push")
public class JPushConfig {

    /**
     * 用户端-推送-key
     */
    private String pushUserKey;

    /**
     * 用户端-推送-密钥
     */
    private String pushUserSecret;

    /**
     * 商家端-推送-key
     */
    private String pushCustomerKey;

    /**
     * 商家端-推送-密钥
     */
    private String pushCustomerSecret;

    /**
     * 此字段的值是用来指定本推送要推送的apns环境，false表示开发，true表示生产；对android和自定义消息无意义
     */
    private Boolean isApnsProduction;
}
