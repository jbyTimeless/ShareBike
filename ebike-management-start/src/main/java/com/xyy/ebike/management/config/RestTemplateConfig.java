package com.xyy.ebike.management.config;

import org.apache.http.client.HttpClient;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.retry.backoff.FixedBackOffPolicy;
import org.springframework.retry.policy.SimpleRetryPolicy;
import org.springframework.retry.support.RetryTemplate;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * @author JIA BOYAN
 * @date 2025/7/31
 */
@Configuration
public class RestTemplateConfig {

    // 连接池定期清理线程池
    private final ScheduledExecutorService connectionCleaner = Executors.newSingleThreadScheduledExecutor();

    @Bean
    public PoolingHttpClientConnectionManager connectionManager() {
        PoolingHttpClientConnectionManager cm = new PoolingHttpClientConnectionManager();
        // 1. 合理设置连接池大小（根据实际并发需求调整）
        cm.setMaxTotal(500); // 全局最大连接数（不宜过大，避免资源耗尽）
        cm.setDefaultMaxPerRoute(200); // 单路由最大连接数

        // 2. 启动定期清理无效连接的任务（比evictIdleConnections更主动）
        connectionCleaner.scheduleAtFixedRate(() -> {
            cm.closeExpiredConnections();
            cm.closeIdleConnections(30, TimeUnit.SECONDS);
        }, 0, 10, TimeUnit.SECONDS); // 每10秒执行一次

        return cm;
    }

    @Bean
    public HttpClient httpClient(PoolingHttpClientConnectionManager connectionManager) {
        // 3. 优化超时设置，避免服务器端先关闭连接
        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectTimeout(5000) // 连接建立超时（根据网络情况调整）
                .setSocketTimeout(15000) // 数据传输超时（应大于服务器处理时间）
                .setConnectionRequestTimeout(3000) // 从连接池获取连接的超时
                .build();

        return HttpClients.custom()
                .setConnectionManager(connectionManager)
                .setDefaultRequestConfig(requestConfig)
                // 4. 配置连接保持活跃，发送心跳包
                .setKeepAliveStrategy((response, context) -> 30 * 1000) // 30秒保持连接
                // 5. 更积极的连接清理策略
                .evictIdleConnections(20, TimeUnit.SECONDS) // 20秒空闲连接清理
                .evictExpiredConnections()
                .setConnectionTimeToLive(3, TimeUnit.MINUTES) // 缩短连接存活时间，避免长期连接失效
                .build();
    }

    @Bean
    public HttpComponentsClientHttpRequestFactory requestFactory(HttpClient httpClient) {
        HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory(httpClient);
        // 6. 缓冲请求体，避免因请求体过大导致的连接中断
        factory.setBufferRequestBody(true);
        // 7. 设置读取超时（与SocketTimeout保持一致）
        factory.setReadTimeout(15000);
        return factory;
    }

    @Bean
    public RestTemplate restTemplate(HttpComponentsClientHttpRequestFactory requestFactory) {
        RestTemplate restTemplate = new RestTemplate(requestFactory);

        // 8. 修复中文乱码
        restTemplate.getMessageConverters().forEach(converter -> {
            if (converter instanceof StringHttpMessageConverter) {
                StringHttpMessageConverter stringConverter = (StringHttpMessageConverter) converter;
                stringConverter.setDefaultCharset(StandardCharsets.UTF_8);
                stringConverter.setWriteAcceptCharset(false);
            }
        });

        return restTemplate;
    }

    // 9. 配置重试机制，应对临时连接失败
    @Bean
    public RetryTemplate retryTemplate() {
        RetryTemplate retryTemplate = new RetryTemplate();

        // 重试策略：遇到特定异常时重试
        Map<Class<? extends Throwable>, Boolean> retryableExceptions = new HashMap<>();
        retryableExceptions.put(java.io.IOException.class, true); // 网络IO异常重试
        retryableExceptions.put(org.springframework.web.client.ResourceAccessException.class, true); // 资源访问异常重试
        SimpleRetryPolicy retryPolicy = new SimpleRetryPolicy(3, retryableExceptions); // 最多重试3次
        retryTemplate.setRetryPolicy(retryPolicy);

        // 退避策略：每次重试间隔1秒
        FixedBackOffPolicy backOffPolicy = new FixedBackOffPolicy();
        backOffPolicy.setBackOffPeriod(1000); // 1秒后重试
        retryTemplate.setBackOffPolicy(backOffPolicy);

        return retryTemplate;
    }
}
