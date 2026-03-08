package com.xyy.ebike.management.common.enums;

import lombok.Getter;

@Getter
public enum BatteryStatusEnum {
    MOVE("0", "移动"),
    STATIC("1", "静止"),
    STORAGE("2", "存储"),
    SLEEP("3", "休眠");

    private final String code;
    private final String status;

    BatteryStatusEnum(String code, String status) {
        this.code = code;
        this.status = status;
    }

    public static String getStatusByCode(String code) {
        for (BatteryStatusEnum batteryStatus : BatteryStatusEnum.values()) {
            if (batteryStatus.getCode().equals(code)) {
                return batteryStatus.getStatus();
            }
        }
        return "未知状态";
    }
}
