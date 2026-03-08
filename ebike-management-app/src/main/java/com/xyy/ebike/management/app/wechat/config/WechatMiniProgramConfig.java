package com.xyy.ebike.management.app.wechat.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

/**
 * 微信小程序配置参数
 * 用于订阅消息、用户授权等场景
 * @author JIA BOYAN
 */
@Data
@Component
@ConfigurationProperties(prefix = "wechat.mini")
@RefreshScope
public class WechatMiniProgramConfig {
    // 小程序唯一标识
    private String appId;
    // 小程序密钥
    private String appSecret;
    // 电池换电订阅消息模板 ID（在小程序后台「订阅消息」模块配置）
    private String batteryNoticeTemplateId;
    // 消息跳转小程序路径（如 "/pages/battery/swap?batteryId={batteryId}" ）
    private String miniJumpPath;
}