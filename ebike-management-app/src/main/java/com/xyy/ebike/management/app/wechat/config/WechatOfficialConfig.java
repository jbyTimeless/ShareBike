package com.xyy.ebike.management.app.wechat.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

/**
 * 微信公众号配置参数
 * @author JIA BOYAN
 */
@Data
@Component
@ConfigurationProperties(prefix = "wechat.official")
@RefreshScope
public class WechatOfficialConfig {
    // 公众号appid（在微信公众平台获取）
    private String appId;
    // 公众号appsecret（在微信公众平台获取）
    private String appSecret;
    // 电池电量通知模板ID（在公众号后台"模板消息"中配置）
    private String batteryNoticeTemplateId;
    // 消息点击跳转的URL（可选，如电池详情页）
    private String jumpUrl;
}