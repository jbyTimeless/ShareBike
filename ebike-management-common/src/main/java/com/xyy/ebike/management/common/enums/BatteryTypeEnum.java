package com.xyy.ebike.management.common.enums;

import lombok.Getter;

@Getter
public enum BatteryTypeEnum {
    TYPE_48V30AH(1, "48V30Ah"),
    TYPE_48V50AH(2, "48V50Ah"),
    TYPE_60V55AH(3, "60V55Ah"),
    TYPE_72V50AH(4, "72V50Ah");

    private final int code;
    private final String type;

    BatteryTypeEnum(int code, String type) {
        this.code = code;
        this.type = type;
    }

    public static String getTypeByCode(int code) {
        for (BatteryTypeEnum batteryType : BatteryTypeEnum.values()) {
            if (batteryType.getCode() == code) {
                return batteryType.getType();
            }
        }
        return "未知电池型号";
    }
}
