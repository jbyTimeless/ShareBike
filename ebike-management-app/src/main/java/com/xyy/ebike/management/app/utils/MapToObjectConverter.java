package com.xyy.ebike.management.app.utils;

import com.xyy.ebike.management.api.dataobject.DeviceBatteryDO;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;

/**
 * 下划线命名Map转对象工具类（修复类型转换异常，支持基本类型null安全）
 *
 * @author JIA BOYAN
 * @date 2025/7/29
 */
public class MapToObjectConverter {

    /**
     * 将下划线命名的Map转换为指定类型的对象（支持父类字段，跳过不存在的字段）
     */
    public static <T> T convert(Map<String, Object> map, Class<T> clazz) {
        try {
            T instance = clazz.getDeclaredConstructor().newInstance();
            // 存储目标类及其父类的所有字段（key为字段名，支持父类字段）
            Map<String, Field> fieldMap = new HashMap<>();
            Class<?> currentClass = clazz;
            while (currentClass != null) { // 遍历所有父类
                for (Field field : currentClass.getDeclaredFields()) {
                    // 只存储第一次出现的字段（子类优先）
                    fieldMap.putIfAbsent(field.getName(), field);
                }
                currentClass = currentClass.getSuperclass();
            }

            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String snakeKey = entry.getKey();
                Object value = entry.getValue();
                String camelKey = toCamelCase(snakeKey);
                Field field = fieldMap.get(camelKey);

                if (field == null) {
                    continue; // 跳过不存在的字段
                }

                field.setAccessible(true);
                Class<?> targetType = field.getType();

                try {
                    Object convertedValue = convertValue(value, targetType);
                    // 对基本类型的null值设置默认值（避免NullPointerException）
                    convertedValue = handlePrimitiveDefault(convertedValue, targetType);
                    field.set(instance, convertedValue);
                } catch (Exception e) {
                    // 增强异常信息，方便排查哪个字段出问题
                    throw new RuntimeException(
                            String.format("字段 [%s] 转换失败：值=%s（类型=%s），目标类型=%s",
                                    field.getName(), value,
                                    value != null ? value.getClass().getSimpleName() : "null",
                                    targetType.getSimpleName()),
                            e
                    );
                }
            }

            return instance;
        } catch (InstantiationException | IllegalAccessException |
                 InvocationTargetException | NoSuchMethodException e) {
            throw new RuntimeException("对象实例化失败：" + clazz.getName(), e);
        }
    }

    /**
     * 下划线转驼峰（保持原逻辑，增加注释）
     */
    private static String toCamelCase(String snakeCase) {
        if (snakeCase == null || snakeCase.isEmpty()) {
            return snakeCase;
        }
        StringBuilder camelCase = new StringBuilder();
        boolean nextUpperCase = false;
        for (int i = 0; i < snakeCase.length(); i++) {
            char c = snakeCase.charAt(i);
            if (c == '_') {
                nextUpperCase = true;
            } else {
                if (nextUpperCase) {
                    camelCase.append(Character.toUpperCase(c));
                    nextUpperCase = false;
                } else {
                    camelCase.append(Character.toLowerCase(c));
                }
            }
        }
        return camelCase.toString();
    }

    /**
     * 类型转换（核心优化：补充String类型处理和更多兼容转换）
     */
    private static Object convertValue(Object value, Class<?> targetType) {
        if (value == null) {
            return null;
        }

        // 目标类型为当前值类型，直接返回
        if (targetType.isInstance(value)) {
            return value;
        }

        // 1. 处理String类型（任意值转字符串）
        if (targetType == String.class) {
            return String.valueOf(value);
        }

        // 2. 处理LocalDateTime（增强日期解析能力）
        if (targetType == LocalDateTime.class) {
            if (value instanceof String) {
                String dateStr = (String) value;
                // 常用日期时间格式列表，可根据实际需求扩展
                DateTimeFormatter[] formatters = {
                        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"),
                        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"),
                        DateTimeFormatter.ofPattern("yyyy-MM-dd"),
                        DateTimeFormatter.ISO_LOCAL_DATE_TIME,
                        DateTimeFormatter.ISO_OFFSET_DATE_TIME,
                        DateTimeFormatter.ISO_ZONED_DATE_TIME
                };

                for (DateTimeFormatter formatter : formatters) {
                    try {
                        return LocalDateTime.parse(dateStr, formatter);
                    } catch (DateTimeParseException ignored) {
                        // 尝试下一个格式
                    }
                }

                // 尝试其他可能的格式
                try {
                    // 尝试解析只有日期的情况
                    return LocalDateTime.parse(dateStr + " 00:00:00",
                            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                } catch (Exception e) {
                    throw new IllegalArgumentException("日期格式不支持：" + dateStr);
                }
            } else {
                throw new IllegalArgumentException("不能将非字符串转为LocalDateTime：" + value.getClass().getSimpleName());
            }
        }

        // 3. 处理BigDecimal（增强对各种数字格式的支持）
        if (targetType == BigDecimal.class) {
            if (value instanceof Number) {
                return new BigDecimal(value.toString());
            } else if (value instanceof String) {
                try {
                    // 处理科学计数法等特殊格式
                    return new BigDecimal((String) value);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("不能将字符串 [" + value + "] 转为BigDecimal", e);
                }
            } else {
                throw new IllegalArgumentException("不能将" + value.getClass().getSimpleName() + "转为BigDecimal");
            }
        }

        // 4. 处理布尔类型（支持更多场景）
        if (targetType == Boolean.class || targetType == boolean.class) {
            if (value instanceof String) {
                String strVal = ((String) value).trim();
                if ("true".equalsIgnoreCase(strVal) || "1".equals(strVal)) {
                    return true;
                } else if ("false".equalsIgnoreCase(strVal) || "0".equals(strVal)) {
                    return false;
                } else {
                    throw new IllegalArgumentException("不能将字符串 [" + strVal + "] 转为布尔值");
                }
            } else if (value instanceof Number) {
                return ((Number) value).intValue() != 0;
            } else {
                throw new IllegalArgumentException("不能将" + value.getClass().getSimpleName() + "转为Boolean");
            }
        }

        // 5. 处理整数类型（int/Integer）
        if (targetType == Integer.class || targetType == int.class) {
            if (value instanceof Number) {
                return ((Number) value).intValue();
            } else if (value instanceof String) {
                try {
                    return Integer.parseInt(((String) value).trim());
                } catch (NumberFormatException e) {
                    // 尝试先转为BigDecimal再取整，支持类似"123.0"的字符串
                    return new BigDecimal((String) value).intValueExact();
                }
            } else {
                throw new IllegalArgumentException("不能将" + value.getClass().getSimpleName() + "转为Integer");
            }
        }

        // 6. 处理长整数（long/Long）
        if (targetType == Long.class || targetType == long.class) {
            if (value instanceof Number) {
                return ((Number) value).longValue();
            } else if (value instanceof String) {
                try {
                    return Long.parseLong(((String) value).trim());
                } catch (NumberFormatException e) {
                    // 尝试先转为BigDecimal再取整，支持类似"1234567890123.0"的字符串
                    return new BigDecimal((String) value).longValueExact();
                }
            } else {
                throw new IllegalArgumentException("不能将" + value.getClass().getSimpleName() + "转为Long");
            }
        }

        // 7. 处理浮点类型（float/Float）
        if (targetType == Float.class || targetType == float.class) {
            if (value instanceof Number) {
                return ((Number) value).floatValue();
            } else if (value instanceof String) {
                return Float.parseFloat(((String) value).trim());
            } else {
                throw new IllegalArgumentException("不能将" + value.getClass().getSimpleName() + "转为Float");
            }
        }

        // 8. 处理双精度（double/Double）
        if (targetType == Double.class || targetType == double.class) {
            if (value instanceof Number) {
                return ((Number) value).doubleValue();
            } else if (value instanceof String) {
                return Double.parseDouble(((String) value).trim());
            } else {
                throw new IllegalArgumentException("不能将" + value.getClass().getSimpleName() + "转为Double");
            }
        }

        // 9. 其他未覆盖的类型（抛出明确异常，避免隐性错误）
        throw new UnsupportedOperationException(
                "未支持的类型转换：值类型=" + value.getClass().getSimpleName() +
                        "，目标类型=" + targetType.getSimpleName()
        );
    }

    /**
     * 处理基本类型的null值（设置默认值，避免NullPointerException）
     */
    private static Object handlePrimitiveDefault(Object value, Class<?> targetType) {
        if (value != null) {
            return value;
        }
        // 基本类型的默认值
        if (targetType == int.class) {
            return 0;
        } else if (targetType == long.class) {
            return 0L;
        } else if (targetType == float.class) {
            return 0F;
        } else if (targetType == double.class) {
            return 0D;
        } else if (targetType == boolean.class) {
            return false;
        } else if (targetType == char.class) {
            return '\0';
        }
        // 引用类型允许null
        return null;
    }

    // 测试方法（增加更多边缘测试场景）
    public static void main(String[] args) {
        Map<String, Object> map = new HashMap<>();

        // 正常场景
        map.put("dev_id", 12345); // 数字转String
        map.put("txn_no", "1627890123456"); // 字符串转Long
        map.put("battery_status", true); // 布尔值转String

        // 特殊类型转换
        map.put("soc", "85.5"); // 字符串转BigDecimal
        map.put("create_time", "2025-07-29T15:30:00Z"); // ISO格式日期
        map.put("balance_flag", 1); // 数字转Boolean

        // 基本类型null场景
        map.put("battery_cell_voltage_series_count", null); // int字段，应为0

        // 其他边缘场景
        map.put("longitude", "116.397228"); // 字符串转BigDecimal
        map.put("ambient_temperature", "25.5"); // 字符串转BigDecimal
        map.put("cycle_count", "50"); // 字符串转Integer
        map.put("gsm_signal_strength", 99); // 数字转Integer

        // 不存在的字段（自动跳过）
        map.put("unknown_field", "跳过我");

        // 可能出错的场景
        map.put("total_voltage", "invalid_number"); // 应该抛出异常
        map.put("device_reset", "maybe"); // 应该抛出异常

        try {
            DeviceBatteryDO device = convert(map, DeviceBatteryDO.class);
            System.out.println("devId: " + device.getDevId());
            System.out.println("txnNo: " + device.getTxnNo());
            System.out.println("batteryStatus: " + device.getBatteryStatus());
            System.out.println("soc: " + device.getSoc());
            System.out.println("createTime: " + device.getCreateTime());
            System.out.println("balanceFlag: " + device.getBalanceFlag());
            System.out.println("batteryCellVoltageSeriesCount: " + device.getBatteryCellVoltageSeriesCount());
            System.out.println("longitude: " + device.getLongitude());
            System.out.println("ambientTemperature: " + device.getAmbientTemperature());
            System.out.println("cycleCount: " + device.getCycleCount());
            System.out.println("gsmSignalStrength: " + device.getGsmSignalStrength());
        } catch (Exception e) {
            System.err.println("转换失败：" + e.getMessage());
            e.printStackTrace();
        }
    }
}