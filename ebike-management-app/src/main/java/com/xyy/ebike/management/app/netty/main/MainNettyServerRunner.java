package com.xyy.ebike.management.app.netty.main;

import com.xyy.ebike.management.app.netty.NettyServer;
import com.xyy.ebike.management.common.config.NettyConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * 主端口Netty服务器启动器
 * 启动10001端口的Netty服务
 */
@Slf4j
@Component
@Order(1) // 优先启动主端口
public class MainNettyServerRunner implements CommandLineRunner {

    @Autowired
    @Qualifier("mainNettyServer")
    private NettyServer mainNettyServer;

    @Autowired
    private NettyConfig nettyConfig;

    @Override
    public void run(String... args) throws Exception {
        // 启动主端口服务
        mainNettyServer.start(nettyConfig.getMain().getPort());
        log.info("主端口Netty服务已启动，端口: {}", nettyConfig.getMain().getPort());
    }
}
