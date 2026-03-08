package com.xyy.ebike.management.app.netty.main;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.app.netty.ChannelManager;
import com.xyy.ebike.management.app.netty.ServerIpAddress;
import com.xyy.ebike.management.common.constant.DeviceRedisKey;
import com.xyy.ebike.management.common.config.NettyConfig;
import com.xyy.redis.RedisMapper;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.EventLoop;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/**
 * @author JIA BOYAN
 * 主端口通道管理器（10001端口专用）
 * 处理主端口设备连接映射和核心业务逻辑
 * 完善线程安全、增强资源释放、提升查询效率、强化异常处理
 */
@Slf4j
@Component("mainChannelManager")
public class MainChannelManager implements ChannelManager {

    // 通道映射存储：端口地址 -> 通道
    private final ConcurrentMap<String, Channel> channelMap = new ConcurrentHashMap<>(8192);
    // 设备ID -> 通道映射（核心业务映射）
    private final ConcurrentMap<String, Channel> deviceChannelMap = new ConcurrentHashMap<>(8192);
    // 反向映射：通道 -> 设备ID（提升查询效率，O(1)获取设备ID）
    private final ConcurrentMap<Channel, String> channelDeviceMap = new ConcurrentHashMap<>(8192);

    // 并发控制：可重入锁保障多步操作原子性
    private final ReentrantLock channelLock = new ReentrantLock();

    // 依赖注入（强制非null校验）
    private final RedisMapper redisMapper;
    private final ServerIpAddress serverIpAddress;
    private final NettyConfig.MainConfig mainConfig;
    private final long redisTimeoutSeconds;

    @Autowired
    public MainChannelManager(RedisMapper redisMapper,
                              ServerIpAddress serverIpAddress,
                              NettyConfig nettyConfig) {
        this.redisMapper = Objects.requireNonNull(redisMapper, "RedisMapper不能为null");
        this.serverIpAddress = Objects.requireNonNull(serverIpAddress, "ServerIpAddress不能为null");
        this.mainConfig = Objects.requireNonNull(nettyConfig.getMain(), "Netty主配置不能为null");
        this.redisTimeoutSeconds = DeviceRedisKey.DEVICE_ID_CHANNEL_MAIN.getTimeout();
    }

    /**
     * 添加通道映射（主端口连接建立时调用）
     * 仅记录端口地址与通道的映射，不绑定设备ID
     */
    public void addChannel(Channel channel) {
        if (channel == null || channel.remoteAddress() == null) {
            log.warn("[MainChannelManager] 无效通道（null或无远程地址），跳过添加");
            return;
        }

        String key = channel.remoteAddress().toString();
        // 原子操作：避免并发重复添加
        if (channelMap.putIfAbsent(key, channel) == null) {
            log.info("[MainChannelManager] 新增主端口通道: {}", key);
        } else {
            log.debug("[MainChannelManager] 通道{}已存在，无需重复添加", key);
        }
    }

    /**
     * 移除通道及所有关联映射（核心清理方法）
     * 彻底释放通道相关的所有资源（映射+Redis+通道本身）
     */
    public void removeChannel(Channel channel) {
        if (channel == null) {
            return;
        }

        channelLock.lock();
        try {
            // 1. 从反向映射快速获取设备ID（避免遍历）
            String deviceId = channelDeviceMap.get(channel);

            // 2. 清理端口-通道映射
            String key = channel.remoteAddress() != null ? channel.remoteAddress().toString() : null;
            if (key != null && channelMap.remove(key) != null) {
                log.info("[MainChannelManager] 移除主端口通道映射: {}", key);
            }

            // 3. 清理设备-通道双向映射（确保原子性）
            if (deviceId != null) {
                // 仅当设备仍绑定当前通道时才清理（避免并发冲突）
                if (deviceChannelMap.remove(deviceId, channel)) {
                    channelDeviceMap.remove(channel);
                    redisMapper.delete(getRedisKey(deviceId));
                    log.info("[MainChannelManager] 移除设备{}的主端口通道映射", deviceId);
                }
            } else {
                // 无设备ID的通道：直接清理反向映射
                channelDeviceMap.remove(channel);
            }

            // 4. 安全关闭通道（符合Netty线程模型）
            closeChannelSafely(channel, key);

        } finally {
            channelLock.unlock(); // 确保锁最终释放，避免死锁
        }
    }

    /**
     * 绑定设备ID到主端口通道（强制覆盖旧连接）
     * 确保设备与通道的一对一映射关系
     */
    public void bindDeviceId(String deviceId, Channel channel) {
        // 严格参数校验（避免无效数据）
        if (deviceId == null || deviceId.trim().isEmpty()) {
            log.error("[MainChannelManager] 设备ID不能为空或空字符串");
            return;
        }
        if (channel == null || !channel.isActive()) {
            log.error("[MainChannelManager] 通道无效（null或已关闭），设备{}绑定失败", deviceId);
            return;
        }

        channelLock.lock();
        try {
            // 1. 清理旧连接（若存在，避免重复绑定）
            Channel oldChannel = deviceChannelMap.get(deviceId);
            if (oldChannel != null && oldChannel != channel) {
                log.warn("[MainChannelManager] 设备{}存在主端口旧连接，开始清理", deviceId);
                removeChannel(oldChannel); // 递归调用，确保旧连接彻底释放
            }

            // 2. 建立双向映射
            deviceChannelMap.put(deviceId, channel);
            channelDeviceMap.put(channel, deviceId);

            // 3. 写入Redis（带3次重试，应对网络抖动）
            boolean redisSuccess = false;
            for (int i = 0; i < 3; i++) {
                try {
                    redisMapper.set(
                            getRedisKey(deviceId),
                            serverIpAddress.getIpAddress(),
                            redisTimeoutSeconds,
                            TimeUnit.SECONDS
                    );
                    redisSuccess = true;
                    break;
                } catch (Exception e) {
                    log.error("[MainChannelManager] 设备{}Redis写入失败（重试第{}次）", deviceId, i + 1, e);
                    if (i < 2) { // 最后一次失败不睡眠，避免阻塞
                        TimeUnit.MILLISECONDS.sleep(100);
                    }
                }
            }

            // 4. Redis失败时回滚（确保映射与Redis一致）
            if (!redisSuccess) {
                deviceChannelMap.remove(deviceId, channel);
                channelDeviceMap.remove(channel, deviceId);
                closeChannelSafely(channel, channel.remoteAddress().toString());
                throw new IllegalStateException("设备" + deviceId + "Redis绑定失败，已回滚通道映射");
            }

            log.info("[MainChannelManager] 设备{}绑定主端口通道成功，地址:{}", deviceId, channel.remoteAddress());

        } catch (Exception e) {
            log.error("[MainChannelManager] 设备{}绑定主端口通道失败", deviceId, e);
        } finally {
            channelLock.unlock();
        }
    }

    /**
     * 检查设备连接是否被拒绝（核心校验逻辑）
     * 规则：同一设备不允许同时在不同地址建立活跃连接
     */
    public boolean isDeviceConnectRejected(ChannelHandlerContext ctx, String devId) {
        // 非法参数直接拒绝
        if (devId == null || devId.trim().isEmpty() || ctx == null || ctx.channel() == null) {
            log.warn("[MainChannelManager] 设备ID或通道为空，拒绝主端口连接");
            return true;
        }

        Channel newChannel = ctx.channel();
        String newAddress = newChannel.remoteAddress() != null ? newChannel.remoteAddress().toString() : null;

        channelLock.lock();
        try {
            Channel existingChannel = deviceChannelMap.get(devId);

            // 情况1：无旧连接 → 允许连接
            if (existingChannel == null) {
                return false;
            }

            // 情况2：旧连接就是当前新连接 → 允许连接（重连场景）
            if (existingChannel == newChannel) {
                return false;
            }

            // 情况3：旧连接已失效 → 清理并允许新连接
            if (!existingChannel.isActive() || !existingChannel.isWritable()) {
                log.warn("[MainChannelManager] 设备{}主端口旧连接已失效，清理后允许新连接", devId);
                removeChannel(existingChannel);
                return false;
            }

            // 情况4：Redis映射已失效 → 清理并允许新连接
            if (redisMapper.get(getRedisKey(devId)) == null) {
                log.warn("[MainChannelManager] 设备{}主端口Redis映射失效，清理后允许新连接", devId);
                removeChannel(existingChannel);
                return false;
            }

            // 情况5：新旧连接地址不同 → 拒绝新连接
            String existingAddress = existingChannel.remoteAddress() != null ? existingChannel.remoteAddress().toString() : null;
            if (!Objects.equals(existingAddress, newAddress)) {
                log.error("[MainChannelManager] 设备{}已在主端口地址{}建立连接，新地址{}的连接",
                        devId, existingAddress, newAddress);
                return true;
            }

            // 其他情况（地址相同）→ 允许连接
            return false;

        } finally {
            channelLock.unlock();
        }
    }

    /**
     * 定期清理不活跃通道（定时任务调用）
     * 确保映射关系与实际通道状态一致
     */
    public void cleanInactiveChannels() {
        channelLock.lock();
        try {
            int deviceCleanCount = 0;
            int channelCleanCount = 0;

            // 1. 清理设备-通道映射中的无效连接（迭代器安全删除）
            Iterator<Map.Entry<String, Channel>> deviceIterator = deviceChannelMap.entrySet().iterator();
            while (deviceIterator.hasNext()) {
                Map.Entry<String, Channel> entry = deviceIterator.next();
                Channel channel = entry.getValue();
                if (!channel.isActive() || !channel.isWritable()) {
                    String deviceId = entry.getKey();
                    deviceIterator.remove(); // 避免ConcurrentModificationException
                    channelDeviceMap.remove(channel);
                    redisMapper.delete(getRedisKey(deviceId));
                    closeChannelSafely(channel, channel.remoteAddress().toString());
                    deviceCleanCount++;
                    log.debug("[MainChannelManager] 清理主端口不活跃设备通道: {}", deviceId);
                }
            }

            // 2. 清理端口-通道映射中的无效连接
            Iterator<Map.Entry<String, Channel>> channelIterator = channelMap.entrySet().iterator();
            while (channelIterator.hasNext()) {
                Map.Entry<String, Channel> entry = channelIterator.next();
                if (!entry.getValue().isActive()) {
                    channelIterator.remove();
                    channelCleanCount++;
                    log.debug("[MainChannelManager] 清理主端口不活跃端口通道: {}", entry.getKey());
                }
            }

            log.info("[MainChannelManager] 主端口清理完成：{}个设备通道，{}个端口通道",
                    deviceCleanCount, channelCleanCount);

        } catch (Exception e) {
            log.error("[MainChannelManager] 主端口清理不活跃通道失败", e);
        } finally {
            channelLock.unlock();
        }
    }

    /**
     * 解绑设备ID（主动解除主端口映射）
     */
    @Override
    public void unbindDeviceId(String deviceId) {
        if (deviceId == null || deviceId.trim().isEmpty()) {
            log.warn("[MainChannelManager] 主端口解绑失败：设备ID为空");
            return;
        }
        removeChannel(deviceId);
    }

    /**
     * 向主端口设备推送消息（确保通道可用，失败自动清理）
     */
    @Override
    public boolean pushToDevice(String deviceId, String message) {
        // 参数校验
        if (deviceId == null || deviceId.trim().isEmpty() || message == null) {
            log.warn("[MainChannelManager] 主端口推送失败：设备ID或消息为空");
            return false;
        }

        Channel channel = deviceChannelMap.get(deviceId);
        // 通道状态检查（活跃+可写）
        if (channel == null || !channel.isActive() || !channel.isWritable()) {
            log.warn("[MainChannelManager] 设备{}主端口推送失败：通道不存在或不可用", deviceId);
            if (channel != null) {
                removeChannel(channel); // 清理无效通道
            }
            return false;
        }

        // 异步推送+结果监听（失败自动清理通道）
        channel.writeAndFlush(message).addListener(future -> {
            if (!future.isSuccess()) {
                log.error("[MainChannelManager] 设备{}主端口消息推送失败", deviceId, future.cause());
                removeChannel(channel);
            }
        });
        return true;
    }

    /**
     * 获取主端口所有在线设备ID
     */
    @Override
    public List<String> getDevIds() {
        return new ArrayList<>(deviceChannelMap.keySet());
    }

    /**
     * 根据设备ID获取主端口通道
     */
    @Override
    public Channel getChannel(String devId) {
        return devId != null ? deviceChannelMap.get(devId) : null;
    }

    /**
     * 根据设备ID移除主端口通道（先查后删，减少锁占用）
     */
    public void removeChannel(String devId) {
        if (devId == null || devId.trim().isEmpty()) {
            return;
        }

        // 无锁获取通道，避免锁内长时间操作
        Channel channel = deviceChannelMap.get(devId);
        if (channel != null) {
            removeChannel(channel);
        }
    }

    /**
     * 根据通道获取设备ID（O(1)效率，从反向映射获取）
     */
    @Override
    public String getDeviceId(Channel channel) {
        return channel != null ? channelDeviceMap.get(channel) : null;
    }

    /**
     * 根据设备ID删除主端口映射（带异常处理和结果返回）
     */
    public Result<String> deleteMapByDevId(String devId) {
        if (devId == null || devId.trim().isEmpty()) {
            return ResultHelper.success("[MainChannelManager] 主端口设备ID为空，无映射可删");
        }

        channelLock.lock();
        try {
            Channel channel = deviceChannelMap.remove(devId);
            if (channel != null) {
                // 同步清理所有关联资源
                channelDeviceMap.remove(channel);
                String key = channel.remoteAddress() != null ? channel.remoteAddress().toString() : null;
                channelMap.remove(key);
                redisMapper.delete(getRedisKey(devId));
                closeChannelSafely(channel, key);
                return ResultHelper.success("[MainChannelManager] 主端口设备" + devId + "映射删除成功");
            } else {
                return ResultHelper.success("[MainChannelManager] 主端口设备" + devId + "无映射记录");
            }
        } catch (Exception e) {
            log.error("[MainChannelManager] 主端口删除设备{}映射失败", devId, e);
            return ResultHelper.exception("[MainChannelManager] 主端口设备" + devId + "映射删除失败：" + e.getMessage());
        } finally {
            channelLock.unlock();
        }
    }

    /**
     * 清空主端口所有映射（谨慎使用，服务重启前清理）
     */
    public Result<String> deleteAllMap() {
        channelLock.lock();
        try {
            // 1. 关闭所有通道（释放Netty资源）
            channelMap.values().forEach(channel ->
                    closeChannelSafely(channel, channel.remoteAddress().toString())
            );

            // 2. 清理所有映射
            channelMap.clear();
            deviceChannelMap.clear();
            channelDeviceMap.clear();

            log.warn("[MainChannelManager] 主端口所有通道映射已清空");
            return ResultHelper.success("[MainChannelManager] 主端口所有映射已清空");
        } catch (Exception e) {
            log.error("[MainChannelManager] 清空主端口所有映射失败", e);
            return ResultHelper.exception("[MainChannelManager] 清空主端口所有映射失败：" + e.getMessage());
        } finally {
            channelLock.unlock();
        }
    }

    /**
     * 安全关闭通道（在通道所属EventLoop线程中执行，避免跨线程问题）
     */
    private void closeChannelSafely(Channel channel, String key) {
        if (channel == null || !channel.isOpen()) {
            return;
        }

        EventLoop eventLoop = channel.eventLoop();
        if (eventLoop.inEventLoop()) {
            doCloseChannel(channel, key);
        } else {
            eventLoop.execute(() -> doCloseChannel(channel, key));
        }
    }

    /**
     * 实际执行通道关闭逻辑（带结果监听）
     */
    private void doCloseChannel(Channel channel, String key) {
        if (channel.isOpen()) {
            channel.close().addListener(future -> {
                if (future.isSuccess()) {
                    log.info("[MainChannelManager] 主端口通道{}已安全关闭", key);
                } else {
                    log.error("[MainChannelManager] 主端口通道{}关闭失败", key, future.cause());
                }
            });
        }
    }

    /**
     * 获取主端口Redis键（与备份端口区分，避免冲突）
     */
    private String getRedisKey(String deviceId) {
        return DeviceRedisKey.DEVICE_ID_CHANNEL_MAIN.format(deviceId);
    }
}