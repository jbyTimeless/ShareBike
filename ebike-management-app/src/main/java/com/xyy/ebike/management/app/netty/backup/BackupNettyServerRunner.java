package com.xyy.ebike.management.app.netty.backup;

import com.xyy.ebike.management.app.netty.NettyServer;
import com.xyy.ebike.management.common.config.NettyConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * 备份端口Netty服务器启动器
 * 启动20001端口的Netty服务
 */
@Slf4j
@Component
@Order(2) // 主端口启动后再启动备份端口
public class BackupNettyServerRunner implements CommandLineRunner {

    @Autowired
    @Qualifier("backupNettyServer")
    private NettyServer backupNettyServer;

    @Autowired
    private NettyConfig nettyConfig;

    @Override
    public void run(String... args) throws Exception {
        // 启动备份端口服务
        backupNettyServer.start(nettyConfig.getBackup().getPort());
        log.info("备份端口Netty服务已启动，端口: {}", nettyConfig.getBackup().getPort());
    }
}
