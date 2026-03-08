package com.xyy.ebike.management.common.enums;

import lombok.Getter;

@Getter
public enum LocationTypeEnum {
    EAST_NORTH("1", "E/N"),
    EAST_SOUTH("2", "E/S"),
    WEST_NORTH("3", "W/N"),
    WEST_SOUTH("4", "W/S"),
    UNKNOWN("5", "GPS未定位");

    private final String code;
    private final String description;

    LocationTypeEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public static String getDescriptionByCode(String code) {
        for (LocationTypeEnum locationType : LocationTypeEnum.values()) {
            if (locationType.getCode().equals(code)) {
                return locationType.getDescription();
            }
        }
        return "未知位置类型";
    }
}
