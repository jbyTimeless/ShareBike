package com.xyy.ebike.management.app.netty.backup;

import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xyy.ebike.management.api.co.CabResult;
import com.xyy.ebike.management.api.entity.Result;
import com.xyy.ebike.management.app.IDeviceBaseInfoService;
import com.xyy.ebike.management.app.gateway.DeviceTcpGateway;
import com.xyy.ebike.management.common.constant.DeviceRedisKey;
import com.xyy.ebike.management.common.constant.DeviceTcpMsgContent;
import com.xyy.ebike.management.common.constant.DeviceTypeContent;
import com.xyy.ebike.management.app.netty.ServerIpAddress;
import com.xyy.redis.RedisMapper;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import java.nio.channels.ClosedChannelException;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * @author JIA BOYAN
 * 备份端口业务处理器（20001端口专用）
 * 处理备份业务逻辑，支持降级功能
 * 修复点：异步处理业务、安全类型转换、优化异常处理、移除冗余清理
 */
@ChannelHandler.Sharable
@Component("backupServerHandler")
@Slf4j
public class BackupServerHandler extends SimpleChannelInboundHandler<String> {

    @Autowired
    private BackupChannelManager backupChannelManager;

    @Autowired
    private DeviceTcpGateway deviceTcpGateway;

    @Autowired
    private IDeviceBaseInfoService deviceBaseInfoService;

    @Autowired
    private ServerIpAddress serverIpAddress;

    @Autowired
    private RedisMapper redisMapper;

    @Autowired
    private ThreadPoolTaskExecutor businessExecutor; // 注入业务线程池

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void channelActive(ChannelHandlerContext ctx) {
        backupChannelManager.addChannel(ctx.channel());
        log.info("[BackupServerHandler] 备份端口客户端连接: {}", ctx.channel().remoteAddress());
    }

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, String msg) {
        log.info("[BackupServerHandler] 备份端口收到数据（地址：{}）: {}", ctx.channel().remoteAddress(), msg);
        log.debug("[BackupServerHandler] 备份端口数据长度: {}", msg.length());

        // 步骤1：快速解析参数（IO线程执行，避免阻塞）
        ParseResult parseResult = parseMessage(msg);
        if (!parseResult.isSuccess()) {
            // 参数解析失败：直接返回错误响应
            if (ctx.channel().isActive()) {
                ctx.writeAndFlush(JSON.toJSONString(Result.error(parseResult.getErrorMsg())));
            }
            return;
        }

        // 步骤2：提交业务逻辑到线程池（IO线程释放，避免阻塞）
        Map<String, Object> messageMap = parseResult.getMessageMap();
        Integer msgType = parseResult.getMsgType();
        String devId = parseResult.getDevId();
        ChannelHandlerContext finalCtx = ctx;

        businessExecutor.submit(() -> {
            try {
                handleBusiness(finalCtx, messageMap, msgType, devId);
            } catch (Exception e) {
                log.error("[BackupServerHandler] 备份端口业务处理异常（devId：{}）", devId, e);
                // 业务异常：返回错误响应，不关闭通道
                if (finalCtx.channel().isActive()) {
                    finalCtx.writeAndFlush(JSON.toJSONString(Result.error("业务处理失败：" + e.getMessage())));
                }
            }
        });
    }

    /**
     * 解析消息参数（IO线程快速执行）
     */
    private ParseResult parseMessage(String msg) {
        // 解析JSON
        Map<String, Object> messageMap;
        try {
            messageMap = objectMapper.readValue(msg, Map.class);
        } catch (JsonProcessingException e) {
            log.error("[BackupServerHandler] 备份端口JSON解析异常: {}", e.getMessage());
            return new ParseResult(false, null, null, null, "JSON解析异常：" + e.getMessage());
        }
        if (messageMap == null) {
            return new ParseResult(false, null, null, null, "消息体不能为空");
        }

        // 安全获取msgType（支持Integer/String类型）
        Integer msgType = safeGetInteger(messageMap, "msgType");
        if (msgType == null) {
            return new ParseResult(false, messageMap, null, null, "msgType必须为整数（或整数格式字符串）");
        }

        // 安全获取devId
        String devId = safeGetString(messageMap, "devId");
        if (devId == null || devId.trim().isEmpty()) {
            return new ParseResult(false, messageMap, msgType, null, "devId不能为空");
        }

        return new ParseResult(true, messageMap, msgType, devId.trim(), null);
    }

    /**
     * 核心业务逻辑（业务线程执行）
     */
    private void handleBusiness(ChannelHandlerContext ctx, Map<String, Object> messageMap, Integer msgType, String devId) {
        // 1. 设备连接校验（备份端口宽松校验）
        if (backupChannelManager.isDeviceConnectRejected(ctx, devId)) {
            //String errorMsg = "该设备不允许连接备份端口";
            //ctx.writeAndFlush(JSON.toJSONString(Result.error(errorMsg)));
            //log.error("[BackupServerHandler] 备份端口设备{}连接被拒绝：{}", devId, errorMsg);

            log.info("[BackupServerHandler] 备份端口设备{}连接被拒绝：该设备已在主端口其他地址占用频道，现在移除旧通道", devId);
            backupChannelManager.removeChannel(devId);
            //return;
        }

        // 2. 处理设备类型
        Integer devType = null;
        if (msgType.equals(DeviceTcpMsgContent.LOGIN)) {
            // 登录消息：从请求中获取devType
            Object devTypeObj = messageMap.get("devType");
            devType = safeGetIntegerFromObj(devTypeObj);
            if (devType == null) {
                ctx.writeAndFlush(JSON.toJSONString(Result.error("devType必须为整数（或整数格式字符串）")));
                log.error("[BackupServerHandler] 备份端口设备{}登录失败：devType格式错误", devId);
                return;
            }
        } else {
            // 业务消息：从数据库查询devType
            devType = deviceBaseInfoService.selectDevTypeByDevId(devId);
            if (devType == null) {
                ctx.writeAndFlush(JSON.toJSONString(Result.error("设备类型查询失败（devId：" + devId + "）")));
                log.error("[BackupServerHandler] 备份端口设备{}业务处理失败：设备类型不存在", devId);
                return;
            }
        }

        // 3. 绑定设备到备份通道
        backupChannelManager.bindDeviceId(devId, ctx.channel());

        // 4. 分发业务逻辑
        if (devType.equals(DeviceTypeContent.BATTERY)) {
            Result result = deviceTcpGateway.selectBatteryMegType(messageMap);
            log.info("[BackupServerHandler] 备份端口回复电池消息（devId：{}）: {}", devId, JSON.toJSONString(result));
            ctx.writeAndFlush(JSON.toJSONString(result));
        } else if (devType.equals(DeviceTypeContent.BATTERY_SWAPPING_CABINET)) {
            messageMap.put("operateTime", LocalDateTime.now()); // 补充操作时间
            CabResult result = deviceTcpGateway.selectBatterySwapCabinet(messageMap);
            if (result == null) {
                log.warn("[BackupServerHandler] 备份端口换电柜消息处理无返回（devId：{}）", devId);
                return;
            }
            log.info("[BackupServerHandler] 备份端口回复换电柜消息（devId：{}）: {}", devId, JSON.toJSONString(result));
            ctx.writeAndFlush(JSON.toJSONString(result));
        } else {
            String errorMsg = "不支持的设备类型：" + devType;
            ctx.writeAndFlush(JSON.toJSONString(Result.error(errorMsg)));
            log.warn("[BackupServerHandler] 备份端口设备{}业务处理失败：{}", devId, errorMsg);
        }
    }

    /**
     * 异常处理（分类处理：致命异常才关闭通道）
     */
    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        String devId = backupChannelManager.getDeviceId(ctx.channel());
        log.error("[BackupServerHandler] 备份端口连接异常（devId：{}）: {}", devId, cause.getMessage(), cause);

        // 分类处理异常：仅致命异常关闭通道
        if (isFatalException(cause)) {
            // 致命异常：清理通道并关闭
            backupChannelManager.removeChannel(ctx.channel());
            ctx.close().addListener(future -> {
                if (!future.isSuccess()) {
                    log.error("[BackupServerHandler] 备份端口通道关闭失败（devId：{}）", devId, future.cause());
                }
            });
        } else {
            // 可恢复异常：仅返回错误响应，不关闭通道
            if (ctx.channel().isActive()) {
                ctx.writeAndFlush(JSON.toJSONString(Result.error("临时异常，请重试：" + cause.getMessage())));
            }
        }
    }

    /**
     * 客户端断开连接（仅清理通道，移除冗余操作）
     */
    @Override
    public void channelInactive(ChannelHandlerContext ctx) {
        String devId = backupChannelManager.getDeviceId(ctx.channel());
        backupChannelManager.removeChannel(ctx.channel()); // removeChannel已包含所有清理逻辑
        log.info("[BackupServerHandler] 备份端口客户端断开连接（devId：{}，地址：{}）",
                devId, ctx.channel().remoteAddress());
    }

    /**
     * 判断是否为致命异常（需要关闭通道）
     */
    private boolean isFatalException(Throwable cause) {
        return cause instanceof ClosedChannelException // 通道已关闭
                || cause instanceof io.netty.channel.ChannelPipelineException // 管道异常
                || cause instanceof java.io.IOException // 连接被强制断开
                || cause instanceof java.net.SocketException; // socket异常
    }

    /**
     * 安全获取Integer（支持Integer/String类型）
     */
    private Integer safeGetInteger(Map<String, Object> map, String key) {
        Object value = map.get(key);
        if (value == null) {
            return null;
        }
        if (value instanceof Integer) {
            return (Integer) value;
        }
        if (value instanceof String) {
            try {
                return Integer.parseInt((String) value);
            } catch (NumberFormatException e) {
                log.warn("[BackupServerHandler] 字段{}（值：{}）无法转为整数", key, value);
                return null;
            }
        }
        log.warn("[BackupServerHandler] 字段{}类型不支持（值：{}，类型：{}）", key, value, value.getClass());
        return null;
    }

    /**
     * 安全获取String（支持任意类型转String）
     */
    private String safeGetString(Map<String, Object> map, String key) {
        Object value = map.get(key);
        return value == null ? null : value.toString();
    }

    /**
     * 从Object安全获取Integer（用于devTypeObj）
     */
    private Integer safeGetIntegerFromObj(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof String) {
            try {
                return Integer.parseInt((String) obj);
            } catch (NumberFormatException e) {
                log.warn("[BackupServerHandler] 字段devType（值：{}）无法转为整数", obj);
                return null;
            }
        }
        log.warn("[BackupServerHandler] 字段devType类型不支持（值：{}，类型：{}）", obj, obj.getClass());
        return null;
    }

    /**
     * 消息解析结果封装类
     */
    private static class ParseResult {
        private final boolean success;
        private final Map<String, Object> messageMap;
        private final Integer msgType;
        private final String devId;
        private final String errorMsg;

        public ParseResult(boolean success, Map<String, Object> messageMap, Integer msgType, String devId, String errorMsg) {
            this.success = success;
            this.messageMap = messageMap;
            this.msgType = msgType;
            this.devId = devId;
            this.errorMsg = errorMsg;
        }

        public boolean isSuccess() {
            return success;
        }

        public Map<String, Object> getMessageMap() {
            return messageMap;
        }

        public Integer getMsgType() {
            return msgType;
        }

        public String getDevId() {
            return devId;
        }

        public String getErrorMsg() {
            return errorMsg;
        }
    }
}