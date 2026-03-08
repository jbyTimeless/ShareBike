package com.xyy.ebike.management.app.netty;

import com.xyy.dto.Result;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;

import java.util.List;

/**
 * @author JIA BOYAN
 * 通道管理器接口
 * 定义主备通道管理器的通用方法
 */
public interface ChannelManager {
    void addChannel(Channel channel);
    void removeChannel(Channel channel);
    void bindDeviceId(String deviceId, Channel channel);
    boolean isDeviceConnectRejected(ChannelHandlerContext ctx, String devId);
    void cleanInactiveChannels();
    void unbindDeviceId(String deviceId);
    boolean pushToDevice(String deviceId, String message);
    List<String> getDevIds();
    Channel getChannel(String devId);
    void removeChannel(String devId);
    String getDeviceId(Channel channel);
    Result<String> deleteMapByDevId(String devId);
    Result<String> deleteAllMap();
}
