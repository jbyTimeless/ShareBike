package com.xyy.ebike.management.app.netty.backup;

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
 * 备份端口通道管理器（20001 端口专用）
 * 处理备份端口设备连接映射和业务逻辑（与主端口逻辑隔离）
 * 优化点：完善线程安全、增强资源释放、提升查询效率、强化异常处理
 */
@Slf4j
@Component("backupChannelManager")
public class BackupChannelManager implements ChannelManager {
    // 通道映射存储：端口地址 -> 通道（备份端口独立）
    private final ConcurrentMap<String, Channel> channelMap = new ConcurrentHashMap<>(1024);
    // 设备 ID -> 通道映射（核心业务映射）
    private final ConcurrentMap<String, Channel> deviceChannelMap = new ConcurrentHashMap<>(1024);
    // 反向映射：通道 -> 设备 ID（提升查询效率，O(1) 获取设备 ID）
    private final ConcurrentMap<Channel, String> channelDeviceMap = new ConcurrentHashMap<>(1024);
    // 并发控制：可重入锁保障多步操作原子性（解决复合逻辑并发冲突）
    private final ReentrantLock channelLock = new ReentrantLock();
    // 依赖注入（仅备份端口使用，强制非 null 校验）
    private final RedisMapper redisMapper;
    private final ServerIpAddress serverIpAddress;
    private final NettyConfig.BackupConfig backupConfig;
    // Redis 超时时间（从备份端口配置获取，确保非负）
    private final long redisTimeoutSeconds;

    @Autowired
    public BackupChannelManager(RedisMapper redisMapper,
                                ServerIpAddress serverIpAddress,
                                NettyConfig nettyConfig) {
        this.redisMapper = Objects.requireNonNull(redisMapper, "RedisMapper 不能为 null（备份端口）");
        this.serverIpAddress = Objects.requireNonNull(serverIpAddress, "ServerIpAddress 不能为 null（备份端口）");
        this.backupConfig = Objects.requireNonNull(nettyConfig.getBackup(), "Netty 备份配置不能为 null");
        this.redisTimeoutSeconds = DeviceRedisKey.DEVICE_ID_CHANNEL_BACKUP.getTimeout();

    }

    /**
     * 添加通道映射（备份端口连接建立时调用）
     * 仅记录端口地址与通道的映射，不绑定设备 ID（避免重复添加）
     */
    public void addChannel(Channel channel) {
        if (channel == null || channel.remoteAddress() == null) {
            log.warn("[BackupChannelManager] 无效通道（null 或无远程地址），跳过添加");
            return;
        }

        String key = channel.remoteAddress().toString();
        // 原子操作：仅当通道不存在时添加（避免并发重复添加）
        if (channelMap.putIfAbsent(key, channel) == null) {
            log.info("[BackupChannelManager] 新增备份端口通道: {}", key);
        } else {
            log.debug("[BackupChannelManager] 备份通道已存在，无需重复添加: {}", key);
        }
    }

    /**
     * 移除通道及所有关联映射（核心清理方法）
     * 彻底释放通道相关的所有资源（映射 + Redis + 通道本身）
     */
    public void removeChannel(Channel channel) {
        if (channel == null) {
            return;
        }

        channelLock.lock();
        try {
            // 1. 从反向映射快速获取设备 ID（避免遍历 deviceChannelMap）
            String deviceId = channelDeviceMap.get(channel);
            // 2. 清理端口 - 通道映射（仅当映射存在时移除）
            String key = channel.remoteAddress() != null ? channel.remoteAddress().toString() : null;
            if (key != null && channelMap.remove(key) != null) {
                log.info("[BackupChannelManager] 移除备份端口通道映射: {}", key);
            }
            // 3. 清理设备 - 通道双向映射（确保数据一致性）
            if (deviceId != null) {
                // 原子删除：仅当设备仍绑定当前通道时才清理（避免并发冲突）
                if (deviceChannelMap.remove(deviceId, channel)) {
                    channelDeviceMap.remove(channel);
                    redisMapper.delete(getRedisKey(deviceId));
                    log.info("[BackupChannelManager] 移除备份端口设备 {} 的通道映射", deviceId);
                }
            } else {
                // 无设备 ID 的通道：直接清理反向映射
                channelDeviceMap.remove(channel);
            }
            // 4. 安全关闭通道（确保 Netty 资源释放，避免泄漏）
            closeChannelSafely(channel, key);
        } finally {
            channelLock.unlock(); // 确保锁最终释放（避免死锁）
        }
    }

    /**
     * 绑定设备 ID 到备份端口通道（强制覆盖旧连接）
     * 保持备份端口 "宽松校验" 特性，但确保并发安全
     */
    public void bindDeviceId(String deviceId, Channel channel) {
        // 严格参数校验（避免非法数据导致后续逻辑异常）
        if (deviceId == null || deviceId.trim().isEmpty()) {
            log.error("[BackupChannelManager] 设备 ID 不能为空或空字符串");
            return;
        }
        if (channel == null || !channel.isActive()) {
            log.error("[BackupChannelManager] 通道无效（null 或已关闭），设备 {} 绑定失败", deviceId);
            return;
        }

        channelLock.lock();
        try {
            // 1. 清理旧连接（备份端口仍强制覆盖，避免重复连接）
            Channel oldChannel = deviceChannelMap.get(deviceId);
            if (oldChannel != null && oldChannel != channel) {
                log.warn("[BackupChannelManager] 备份端口设备 {} 存在旧连接，开始清理", deviceId);
                removeChannel(oldChannel); // 递归调用清理方法，确保彻底释放
            }
            // 2. 建立双向映射（设备→通道 + 通道→设备）
            deviceChannelMap.put(deviceId, channel);
            channelDeviceMap.put(channel, deviceId);
            // 3. 写入 Redis（带重试机制，应对网络抖动）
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
                    log.error("[BackupChannelManager] 设备 {} Redis 写入失败（重试第 {} 次）", deviceId, i + 1, e);
                    if (i < 2) { // 最后一次失败不睡眠（避免阻塞过长）
                        TimeUnit.MILLISECONDS.sleep(100);
                    }
                }
            }
            // 4. Redis 失败时回滚（确保映射与 Redis 一致）
            if (!redisSuccess) {
                deviceChannelMap.remove(deviceId, channel); // 原子删除：仅当仍绑定当前通道
                channelDeviceMap.remove(channel, deviceId);
                closeChannelSafely(channel, channel.remoteAddress().toString());
                throw new IllegalStateException("备份端口设备" + deviceId + "Redis 绑定失败，已回滚通道映射");
            }
            log.info("[BackupChannelManager] 备份端口设备 {} 绑定通道成功，地址:{}",
                    deviceId, channel.remoteAddress());
        } catch (Exception e) {
            log.error("[BackupChannelManager] 备份端口设备 {} 绑定通道失败", deviceId, e);
        } finally {
            channelLock.unlock();
        }
    }

    /**
     * 检查备份端口设备是否允许连接（保持备份端口 "宽松校验" 特性）
     * 规则：仅拒绝 "同一设备不同地址的活跃连接"，其他场景允许连接
     */
    public boolean isDeviceConnectRejected(ChannelHandlerContext ctx, String devId) {
        // 非法参数直接拒绝（避免空指针风险）
        if (devId == null || devId.trim().isEmpty() || ctx == null || ctx.channel() == null) {
            log.warn("[BackupChannelManager] 设备 ID 或通道为空，拒绝备份端口连接");
            return true;
        }

        Channel newChannel = ctx.channel();
        String newAddress = newChannel.remoteAddress() != null ? newChannel.remoteAddress().toString() : null;

        channelLock.lock();
        try {
            Channel existingChannel = deviceChannelMap.get(devId);
            // 情况 1：无旧连接 → 允许连接（备份端口宽松特性）
            if (existingChannel == null) {
                return false;
            }
            // 情况 2：旧连接就是当前新连接 → 允许连接（重连场景）
            if (existingChannel == newChannel) {
                return false;
            }
            // 情况 3：旧连接已失效 → 清理并允许新连接（备份端口自动恢复）
            if (!existingChannel.isActive() || !existingChannel.isWritable()) {
                log.warn("[BackupChannelManager] 备份端口设备 {} 旧连接已失效，清理后允许新连接", devId);
                removeChannel(existingChannel);
                return false;
            }
            // 情况 4：Redis 映射已失效 → 清理并允许新连接（与主端口逻辑一致）
            if (redisMapper.get(getRedisKey(devId)) == null) {
                log.warn("[BackupChannelManager] 备份端口设备 {} Redis 映射失效，清理后允许新连接", devId);
                removeChannel(existingChannel);
                return false;
            }
            // 情况 5：新旧连接地址不同 → 拒绝连接（核心校验，避免重复连接）
            String existingAddress = existingChannel.remoteAddress() != null ? existingChannel.remoteAddress().toString() : null;
            if (!Objects.equals(existingAddress, newAddress)) {
                log.error("[BackupChannelManager] 备份端口设备 {} 已在地址 {} 建立连接，新地址 {} 的连接",
                        devId, existingAddress, newAddress);
                return true;
            }
            // 其他情况（如地址相同）→ 允许连接
            return false;
        } finally {
            channelLock.unlock();
        }
    }

    /**
     * 定期清理备份端口不活跃通道（定时任务调用）
     * 确保映射关系与实际通道状态一致，避免资源泄漏
     */
    public void cleanInactiveChannels() {
        channelLock.lock();
        try {
            int deviceCleanCount = 0;
            int channelCleanCount = 0;
            // 1. 清理设备 - 通道映射中的无效连接（迭代器安全删除，避免并发异常）
            Iterator<Map.Entry<String, Channel>> deviceIterator = deviceChannelMap.entrySet().iterator();
            while (deviceIterator.hasNext()) {
                Map.Entry<String, Channel> entry = deviceIterator.next();
                Channel channel = entry.getValue();
                if (!channel.isActive() || !channel.isWritable()) {
                    String deviceId = entry.getKey();
                    deviceIterator.remove(); // 迭代器原子删除（避免 ConcurrentModificationException）
                    channelDeviceMap.remove(channel); // 同步清理反向映射
                    redisMapper.delete(getRedisKey(deviceId)); // 清理 Redis 记录
                    closeChannelSafely(channel, channel.remoteAddress().toString());
                    deviceCleanCount++;
                    log.debug("[BackupChannelManager] 清理备份端口不活跃设备通道: {}", deviceId);
                }
            }
            // 2. 清理端口 - 通道映射中的无效连接（同样使用迭代器安全删除）
            Iterator<Map.Entry<String, Channel>> channelIterator = channelMap.entrySet().iterator();
            while (channelIterator.hasNext()) {
                Map.Entry<String, Channel> entry = channelIterator.next();
                if (!entry.getValue().isActive()) {
                    channelIterator.remove();
                    channelCleanCount++;
                    log.debug("[BackupChannelManager] 清理备份端口不活跃端口通道: {}", entry.getKey());
                }
            }
            log.info("[BackupChannelManager] 清理完成：{} 个设备通道，{} 个端口通道（备份端口）",
                    deviceCleanCount, channelCleanCount);
        } catch (Exception e) {
            log.error("[BackupChannelManager] 备份端口清理不活跃通道失败", e);
        } finally {
            channelLock.unlock();
        }
    }

    /**
     * 解绑设备 ID（备份端口主动解除映射）
     */
    @Override
    public void unbindDeviceId(String deviceId) {
        if (deviceId == null || deviceId.trim().isEmpty()) {
            log.warn("[BackupChannelManager] 解绑失败：设备 ID 为空（备份端口）");
            return;
        }
        removeChannel(deviceId);
    }

    /**
     * 向备份端口设备推送消息（确保通道可用，推送失败自动清理）
     */
    @Override
    public boolean pushToDevice(String deviceId, String message) {
        // 参数校验（避免空指针和无效消息）
        if (deviceId == null || deviceId.trim().isEmpty() || message == null) {
            log.warn("[BackupChannelManager] 推送失败：设备 ID 或消息为空（备份端口）");
            return false;
        }

        Channel channel = deviceChannelMap.get(deviceId);
        // 通道状态检查（活跃 + 可写）
        if (channel == null || !channel.isActive() || !channel.isWritable()) {
            log.warn("[BackupChannelManager] 备份端口设备 {} 推送失败：通道不存在或不可用", deviceId);
            if (channel != null) {
                removeChannel(channel); // 自动清理无效通道
            }
            return false;
        }

        // 异步推送 + 结果监听（推送失败自动清理通道）
        channel.writeAndFlush(message).addListener(future -> {
            if (!future.isSuccess()) {
                log.error("[BackupChannelManager] 备份端口设备 {} 消息推送失败", deviceId, future.cause());
                removeChannel(channel); // 推送失败后清理通道，避免后续无效推送
            }
        });
        return true;
    }

    /**
     * 获取备份端口所有在线设备 ID（返回新列表，避免外部修改内部集合）
     */
    @Override
    public List<String> getDevIds() {
        return new ArrayList<>(deviceChannelMap.keySet());
    }

    /**
     * 根据设备 ID 获取备份端口通道（空安全校验）
     */
    @Override
    public Channel getChannel(String devId) {
        return devId != null ? deviceChannelMap.get(devId) : null;
    }

    /**
     * 根据设备 ID 移除备份端口通道（先查后删，避免锁内长时间操作）
     */
    public void removeChannel(String devId) {
        if (devId == null || devId.trim().isEmpty()) {
            return;
        }
        // 先获取通道（无锁操作，减少锁占用时间）
        Channel channel = deviceChannelMap.get(devId);
        if (channel != null) {
            removeChannel(channel); // 调用核心清理方法
        }
    }

    /**
     * 根据通道获取备份端口设备 ID（O(1) 效率，从反向映射获取）
     */
    @Override
    public String getDeviceId(Channel channel) {
        return channel != null ? channelDeviceMap.get(channel) : null;
    }

    /**
     * 根据设备 ID 删除备份端口映射（带异常处理，返回操作结果）
     */
    public Result<String> deleteMapByDevId(String devId) {
        if (devId == null || devId.trim().isEmpty()) {
            return ResultHelper.success("[BackupChannelManager] 设备 ID 为空，无映射可删（备份端口）");
        }
        channelLock.lock();
        try {
            Channel channel = deviceChannelMap.remove(devId);
            if (channel != null) {
                // 同步清理所有关联映射
                channelDeviceMap.remove(channel);
                String key = channel.remoteAddress() != null ? channel.remoteAddress().toString() : null;
                channelMap.remove(key);
                redisMapper.delete(getRedisKey(devId));
                closeChannelSafely(channel, key); // 关闭通道释放资源
                return ResultHelper.success("[BackupChannelManager] 设备" + devId + "映射删除成功（备份端口）");
            } else {
                return ResultHelper.success("[BackupChannelManager] 设备" + devId + "无映射记录（备份端口）");
            }
        } catch (Exception e) {
            log.error("[BackupChannelManager] 删除设备 {} 映射失败（备份端口）", devId, e);
            return ResultHelper.exception("[BackupChannelManager] 设备" + devId + "映射删除失败：" + e.getMessage() + "（备份端口）");
        } finally {
            channelLock.unlock();
        }
    }

    /**
     * 清空备份端口所有映射（谨慎使用，一般用于服务重启前清理）
     */
    public Result<String> deleteAllMap() {
        channelLock.lock();
        try {
            // 1. 关闭所有通道（确保 Netty 资源释放）
            channelMap.values().forEach(channel ->
                    closeChannelSafely(channel, channel.remoteAddress().toString())
            );
            // 2. 清理所有映射（双向映射 + 端口映射）
            channelMap.clear();
            deviceChannelMap.clear();
            channelDeviceMap.clear();
            log.warn("[BackupChannelManager] 备份端口所有通道映射已清空");
            return ResultHelper.success("[BackupChannelManager] 备份端口所有映射已清空");
        } catch (Exception e) {
            log.error("[BackupChannelManager] 清空备份端口所有映射失败", e);
            return ResultHelper.exception("[BackupChannelManager] 清空备份端口所有映射失败：" + e.getMessage());
        } finally {
            channelLock.unlock();
        }
    }

    /**
     * 安全关闭通道（符合 Netty 线程模型：在通道所属 EventLoop 中执行）
     * 避免跨线程操作通道导致的线程安全问题
     */
    private void closeChannelSafely(Channel channel, String key) {
        if (channel == null || !channel.isOpen()) {
            return;
        }
        EventLoop eventLoop = channel.eventLoop();
        if (eventLoop.inEventLoop()) {
            doCloseChannel(channel, key); // 当前线程是 EventLoop 线程：直接执行
        } else {
            eventLoop.execute(() -> doCloseChannel(channel, key)); // 非 EventLoop 线程：提交任务
        }
    }

    /**
     * 实际执行通道关闭逻辑（带结果监听和日志）
     */
    private void doCloseChannel(Channel channel, String key) {
        if (channel.isOpen()) {
            channel.close().addListener(future -> {
                if (future.isSuccess()) {
                    log.info("[BackupChannelManager] 备份端口通道 {} 已安全关闭", key);
                } else {
                    log.error("[BackupChannelManager] 备份端口通道 {} 关闭失败", key, future.cause());
                }
            });
        }
    }

    /**
     * 获取备份端口 Redis 键（与主端口严格区分，避免键冲突）
     */
    private String getRedisKey(String deviceId) {
        return DeviceRedisKey.DEVICE_ID_CHANNEL_BACKUP.format(deviceId);
    }
}