package com.xyy.ebike.management.common.utils;


import com.xyy.ebike.management.common.enums.CodeEnum;

import java.util.Objects;

/**
 * 枚举工具类
 *
 * @author wxd
 * @date 2021年11月10日10:52:47
 */
public class EnumUtil {
    public static <T extends CodeEnum> T getByCode(Class<T> enumClass, Integer code) {
        for (T each : enumClass.getEnumConstants()) {
            if (Objects.equals(each.getCode(), code)) {
                return each;
            }
        }
        return null;
    }
}
