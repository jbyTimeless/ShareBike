package com.xyy.ebike.management.app.netty;

import com.xyy.ebike.management.app.netty.backup.BackupChannelManager;
import com.xyy.ebike.management.app.netty.backup.BackupNettyServerInitializer;
import com.xyy.ebike.management.app.netty.main.MainChannelManager;
import com.xyy.ebike.management.app.netty.main.MainNettyServerInitializer;
import com.xyy.ebike.management.common.config.NettyConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Netty服务器配置类
 * 配置主备端口的NettyServer实例
 */
@Configuration
public class NettyServerConfig {

    @Autowired
    private NettyConfig nettyConfig;

    // 主端口相关依赖
    @Autowired
    private MainNettyServerInitializer mainNettyServerInitializer;
    @Autowired
    private MainChannelManager mainChannelManager;

    // 备份端口相关依赖
    @Autowired
    private BackupNettyServerInitializer backupNettyServerInitializer;
    @Autowired
    private BackupChannelManager backupChannelManager;

    /**
     * 主端口NettyServer实例（10001）
     */
    @Bean(name = "mainNettyServer")
    public NettyServer mainNettyServer() {
        NettyConfig.MainConfig mainConfig = nettyConfig.getMain();

        return new NettyServer(
                mainConfig.getBossThreads(),
                mainConfig.getWorkerThreads(),
                nettyConfig.getBacklog(),
                nettyConfig.isKeepAlive(),
                mainConfig.getIdleTimeout(),
                mainNettyServerInitializer,
                mainChannelManager,
                "Main"
        );
    }

    /**
     * 备份端口NettyServer实例（20001）
     */
    @Bean(name = "backupNettyServer")
    public NettyServer backupNettyServer() {
        NettyConfig.BackupConfig backupConfig = nettyConfig.getBackup();

        return new NettyServer(
                backupConfig.getBossThreads(),
                backupConfig.getWorkerThreads(),
                nettyConfig.getBacklog(),
                nettyConfig.isKeepAlive(),
                backupConfig.getIdleTimeout(),
                backupNettyServerInitializer,
                backupChannelManager,
                "Backup"
        );
    }
}
