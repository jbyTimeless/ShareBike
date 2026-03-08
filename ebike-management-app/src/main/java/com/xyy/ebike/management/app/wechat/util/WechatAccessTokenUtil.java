package com.xyy.ebike.management.app.wechat.util;

import com.alibaba.fastjson.JSONObject;
import com.xyy.ebike.management.app.wechat.config.WechatOfficialConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.TimeUnit;

/**
 * 微信公众号Access Token工具类
 * @author JIA BOYAN
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class WechatAccessTokenUtil {
    private final RestTemplate restTemplate;
    private final StringRedisTemplate redisTemplate;
    private final WechatOfficialConfig wechatConfig;

    // Access Token缓存键
    private static final String ACCESS_TOKEN_KEY = "wechat:official:access_token:{appId}";
    // Access Token获取接口
    private static final String ACCESS_TOKEN_URL = "https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid=%s&secret=%s";

    /**
     * 获取有效的access_token（优先从缓存获取，失效则重新获取）
     */
    public String getAccessToken() {
        String cacheKey = ACCESS_TOKEN_KEY.replace("{appId}", wechatConfig.getAppId());
        // 1. 从Redis获取缓存
        String accessToken = redisTemplate.opsForValue().get(cacheKey);
        if (accessToken != null) {
            return accessToken;
        }

        // 2. 缓存失效，调用接口获取
        String url = String.format(ACCESS_TOKEN_URL, wechatConfig.getAppId(), wechatConfig.getAppSecret());
        String response = restTemplate.getForObject(url, String.class);
        JSONObject json = JSONObject.parseObject(response);

        // 3. 处理响应结果
        if (json.containsKey("errcode") && json.getInteger("errcode") != 0) {
            log.error("获取微信access_token失败：{}", json.getString("errmsg"));
            throw new RuntimeException("获取微信接口认证失败");
        }

        accessToken = json.getString("access_token");
        int expiresIn = json.getInteger("expires_in"); // 有效期（秒）

        // 4. 缓存access_token（提前200秒过期，避免临界点失效）
        redisTemplate.opsForValue().set(cacheKey, accessToken, expiresIn - 200, TimeUnit.SECONDS);
        log.info("微信access_token获取成功，有效期：{}秒", expiresIn);
        return accessToken;
    }
}