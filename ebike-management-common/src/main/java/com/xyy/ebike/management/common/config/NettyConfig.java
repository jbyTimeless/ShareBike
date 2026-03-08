package com.xyy.ebike.management.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author JIA BOYAN
 * Netty主备配置类
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "netty")
public class NettyConfig {
    // 主端口配置
    private MainConfig main = new MainConfig();
    // 备份端口配置
    private BackupConfig backup = new BackupConfig();
    // 公共配置
    private int backlog = 1024;
    private boolean keepAlive = true;
    private int jsonMaxFrameSize = 20480;

    // 提供BackupConfig的Bean实例
    @Bean
    public BackupConfig backupConfig() {
        return this.backup;
    }

    // 提供MainConfig的Bean实例（可选，按需添加）
    @Bean
    public MainConfig mainConfig() {
        return this.main;
    }

    @Data
    public static class MainConfig {
        private int port = 10001;
        private int bossThreads = 2;
        private int workerThreads = 8;
        private boolean enableCoreBiz = true;
        private long idleTimeout = 300L;
    }

    @Data
    public static class BackupConfig {
        private int port = 20001;
        private int bossThreads = 1;
        private int workerThreads = 4;
        private boolean enableCoreBiz = false;
        private long idleTimeout = 300L;
    }
}
