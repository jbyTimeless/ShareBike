package com.xyy.ebike.management.common.enums;

import lombok.Getter;

/**
 * 机柜状态映射
 * TODO 修改映射
 */
@Getter
public enum CabStatusEnum {
    OFFLINE(0, "离线"),
    NORMAL(1, "正常"),
    ABNORMAL(3, "异常");

    private final int code;
    private final String description;

    CabStatusEnum(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public static String getDescriptionByCode(int code) {
        for (CabStatusEnum status : CabStatusEnum.values()) {
            if (status.getCode() == code) {
                return status.getDescription();
            }
        }
        return "未知状态";
    }



}
