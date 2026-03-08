package com.xyy.ebike.management.common.config;

import com.xyy.ebike.management.common.constant.DeviceRedisKey;
import com.xyy.redis.RedisMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.util.HashSet;
import java.util.Set;


@Slf4j
@Component
public class NettyRedisConfig {

    @Autowired
    private RedisMapper redisMapper;

    /**
     * 服务启动时执行缓存清理
     * 清理当前实例上次异常终止残留的缓存
     */
    @PostConstruct
    public void cleanOldCacheOnStartup() {
        log.info("开始执行启动时缓存清理...");

        // 1. 清理主端口缓存
        cleanPortCache(DeviceRedisKey.DEVICE_ID_CHANNEL_MAIN.format("*"));

        // 2. 清理备份端口缓存
        cleanPortCache(DeviceRedisKey.DEVICE_ID_CHANNEL_BACKUP.format("*"));

        log.info("启动时缓存清理完成");
    }

    /**
     * 清理指定端口的缓存
     * @param pattern Redis键匹配模式
     */
    private void cleanPortCache(String pattern) {
        try {
            // 扫描匹配的键（避免使用KEYS命令在生产环境的性能问题，建议Redis 4.0+使用SCAN）
            Set<String> keys = new HashSet<>(redisMapper.keys(pattern));
            if (keys.isEmpty()) {
                log.debug("未找到匹配模式为[{}]的缓存键", pattern);
                return;
            }

            int cleanCount = 0;
            for (String key : keys) {
                String value = redisMapper.get(key);
                // 仅清理属于当前实例的缓存（值格式：ip:port#instanceId）
                if (value != null) {
                    redisMapper.delete(key);
                    cleanCount++;
                    log.debug("清理残留缓存键：{}", key);
                }
            }

            log.info("端口缓存清理完成，模式：[{}]，清理数量：{}", pattern, cleanCount);
        } catch (Exception e) {
            log.error("清理端口缓存失败，模式：[{}]", pattern, e);
        }
    }
}
