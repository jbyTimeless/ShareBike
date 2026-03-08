package com.xyy.ebike.management.app.mapper;

import java.util.HashMap;
import java.util.Map;

/**
 * 信号量ID与Java类型映射
 * @author JIA BOYAN
 * date 2025/6/19 15:50
 */
public class SignalTypeMapper {
    private static final Map<String, Class<?>> signalTypeMap = new HashMap<>();

    static {
        // ----------------------------
        // 遥测信号处理 (信号ID第6位=1)
        // ----------------------------
        // 经纬度坐标 → Double
        put("01102001", Double.class); // 经度
        put("01103001", Double.class); // 纬度
        put("02111001", Double.class); // 柜子经度
        put("02112001", Double.class); // 柜子纬度

        // 放大100倍的值 → Integer
        put("01110001", Integer.class); // 总电压(V*100)
        put("01111001", Integer.class); // 总电流(A*100)
        put("01113001", Integer.class); // 剩余容量(Ah*100)
        put("02107001", Integer.class); // 换电柜总电压
        put("02108001", Integer.class); // 换电柜总电流

        // 时间/文本信息 → String
        put("01104001", String.class); // GSM小区信息
        put("03104001", String.class); // GSM小区信息(锂电池)
        put("03127001", String.class); // 充电开始时间
        put("03128001", String.class); // 充电结束时间

        // 遥信信号(0)和遥控信号(2) → Integer
        // (默认类型，不需在此处显式添加)
    }

    // 辅助方法简化put操作
    private static void put(String signalId, Class<?> type) {
        signalTypeMap.put(signalId, type);
    }

    // 根据信号量ID获取Java类型
    public static Class<?> getDataType(String signalId) {
        // 1. 先查预定义的映射表
        if (signalTypeMap.containsKey(signalId)) {
            return signalTypeMap.get(signalId);
        }

        // 2. 未定义的信号量按规则推断
        if (signalId.length() < 6) {
            throw new IllegalArgumentException("无效信号量ID: " + signalId);
        }

        // 获取信号类型位 (第6位, 索引5)
        char signalType = signalId.charAt(5);

        switch (signalType) {
            case '0': // 遥信 → 状态值(整数)
            case '2': // 遥控 → 控制命令(整数)
                return Integer.class;

            case '1': // 遥测 → 数值类型
                // 特殊ID段: 01xxxxxx 和 02xxxxxx (GPS/电压等)
                if (signalId.startsWith("01") || signalId.startsWith("02")) {
                    return Double.class;
                }
                return Integer.class; // 其他默认整数

            case '3': // 遥调 → 参数设置(整数)
                return Integer.class;

            default:
                throw new IllegalArgumentException("未知信号类型: " + signalType);
        }
    }
}