package com.xyy.ebike.management.common.enums;

import lombok.Getter;

@Getter
public enum BatteryControlEnum {
    DISCHARGE("0", "放电状态"),
    CHARGE("1", "充电状态"),
    LOAD_PRESENT("2", "负载在位状态"),
    CHARGE_PRESENT("3", "充电在位状态"),
    NO_LOAD("4", "空载状态");

    private final String code;
    private final String description;

    BatteryControlEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public static String getDescriptionByCode(String code) {
        for (BatteryControlEnum control : BatteryControlEnum.values()) {
            if (control.getCode().equals(code)) {
                return control.getDescription();
            }
        }
        return "未知电池控制状态";
    }
}
