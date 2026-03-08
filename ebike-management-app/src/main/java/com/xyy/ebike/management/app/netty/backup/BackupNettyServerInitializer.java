package com.xyy.ebike.management.app.netty.backup;

import com.xyy.ebike.management.common.config.NettyConfig;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.codec.json.JsonObjectDecoder;
import io.netty.handler.codec.string.StringDecoder;
import io.netty.handler.codec.string.StringEncoder;
import io.netty.handler.timeout.IdleStateHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

/**
 * 备份端口通道初始化器（20001端口专用）
 * 配置备份端口的编解码和处理器
 */
@Component("backupNettyServerInitializer")
public class BackupNettyServerInitializer extends ChannelInitializer<SocketChannel> {

    @Autowired
    @Qualifier("backupServerHandler")
    private BackupServerHandler backupServerHandler;

    @Autowired
    private NettyConfig nettyConfig;

    @Override
    protected void initChannel(SocketChannel ch) {
        ChannelPipeline pipeline = ch.pipeline();

        // 1. 备份端口心跳检测（600秒读空闲，比主端口更长）
        pipeline.addLast(new IdleStateHandler(
                nettyConfig.getBackup().getIdleTimeout(),
                0,
                0,
                TimeUnit.SECONDS
        ));

        // 2. 解决TCP粘包/半包（JSON解码）
        pipeline.addLast(new JsonObjectDecoder(nettyConfig.getJsonMaxFrameSize()));

        // 3. 字符串编解码
        pipeline.addLast(new StringDecoder(StandardCharsets.UTF_8));
        pipeline.addLast(new StringEncoder(StandardCharsets.UTF_8));

        // 4. 备份端口业务处理器
        pipeline.addLast(backupServerHandler);
    }
}
