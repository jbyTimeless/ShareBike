package com.xyy.ebike.management.app.netty;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.PreDestroy;
import java.util.concurrent.TimeUnit;

/**
 * @author JIA BOYAN
 * Netty服务器基础类
 * 主备端口共用的服务器实现，通过构造参数区分配置
 */
@Slf4j
public class NettyServer {
    private final EventLoopGroup bossGroup;
    private final EventLoopGroup workerGroup;
    private final ServerBootstrap bootstrap;
    private ChannelFuture channelFuture;
    private final long idleTimeout;
    private final ChannelManager channelManager;
    private final String serverType;

    /**
     * 构造函数（主备端口通用）
     * @param bossThreads boss线程数
     * @param workerThreads worker线程数
     * @param backlog 连接队列大小
     * @param keepAlive 是否保持连接
     * @param idleTimeout 空闲超时时间（秒）
     * @param channelInitializer 通道初始化器（主备不同）
     * @param channelManager 通道管理器（主备不同）
     * @param serverType 服务器类型（"Main"/"Backup"）
     */
    public NettyServer(int bossThreads, int workerThreads, int backlog,
                       boolean keepAlive, long idleTimeout,
                       ChannelInitializer<SocketChannel> channelInitializer,
                       ChannelManager channelManager,
                       String serverType) {
        this.bossGroup = new NioEventLoopGroup(bossThreads);
        this.workerGroup = new NioEventLoopGroup(workerThreads);
        this.idleTimeout = idleTimeout;
        this.channelManager = channelManager;
        this.serverType = serverType;

        this.bootstrap = new ServerBootstrap()
                .group(bossGroup, workerGroup)
                .channel(NioServerSocketChannel.class)
                .option(ChannelOption.SO_BACKLOG, backlog)
                .childOption(ChannelOption.SO_KEEPALIVE, keepAlive)
                .childHandler(channelInitializer);
    }

    /**
     * 启动服务器
     */
    public void start(int port) throws InterruptedException {
        channelFuture = bootstrap.bind(port).sync();
        log.info("[{}NettyServer] 启动成功，端口: {}", serverType, port);

        // 启动定期清理任务（周期=空闲超时时间）
        workerGroup.scheduleAtFixedRate(() -> {
            try {
                channelManager.cleanInactiveChannels();
            } catch (Exception e) {
                log.error("[{}NettyServer] 定期清理不活跃连接失败", serverType, e);
            }
        }, 60, idleTimeout, TimeUnit.SECONDS);
    }

    /**
     * 优雅关闭服务器
     */
    @PreDestroy
    public void shutdown() {
        try {
            workerGroup.shutdownGracefully().sync();
            bossGroup.shutdownGracefully().sync();
        } catch (InterruptedException e) {
            log.error("[{}NettyServer] 关闭时发生中断", serverType, e);
            Thread.currentThread().interrupt();
        }
        log.info("[{}NettyServer] 资源已释放", serverType);
    }
}
