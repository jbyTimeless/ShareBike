package com.xyy.ebike.management.app.wechat.util;

import com.alibaba.fastjson.JSONObject;
import com.xyy.ebike.management.app.wechat.config.WechatMiniProgramConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.TimeUnit;

/**
 * 微信小程序工具类
 * 负责小程序 AccessToken 获取
 * @author JIA BOYAN
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class WechatMiniProgramUtil {
    private final RestTemplate restTemplate;
    private final StringRedisTemplate redisTemplate;
    private final WechatMiniProgramConfig miniProgramConfig;

    // 小程序 AccessToken 缓存键
    private static final String MINI_ACCESS_TOKEN_KEY = "wechat:mini:access_token:{appId}";
    // 小程序 AccessToken 获取接口
    private static final String MINI_ACCESS_TOKEN_URL = "https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid=%s&secret=%s";

    /**
     * 获取小程序有效 AccessToken（优先从缓存取，失效则重新获取）
     */
    public String getMiniAccessToken() {
        String cacheKey = MINI_ACCESS_TOKEN_KEY.replace("{appId}", miniProgramConfig.getAppId());
        String accessToken = redisTemplate.opsForValue().get(cacheKey);
        if (accessToken != null) {
            return accessToken;
        }

        // 缓存失效，调用接口获取
        String url = String.format(MINI_ACCESS_TOKEN_URL,
                miniProgramConfig.getAppId(),
                miniProgramConfig.getAppSecret());
        String response = restTemplate.getForObject(url, String.class);
        JSONObject json = JSONObject.parseObject(response);

        if (json.containsKey("errcode") && json.getInteger("errcode") != 0) {
            log.error("获取小程序 AccessToken 失败：{}", json.getString("errmsg"));
            throw new RuntimeException("小程序 AccessToken 获取失败");
        }

        accessToken = json.getString("access_token");
        int expiresIn = json.getInteger("expires_in");
        // 提前 200 秒过期，避免临界点失效
        redisTemplate.opsForValue().set(cacheKey, accessToken, expiresIn - 200, TimeUnit.SECONDS);
        log.info("小程序 AccessToken 获取成功，有效期 {} 秒", expiresIn);
        return accessToken;
    }
}