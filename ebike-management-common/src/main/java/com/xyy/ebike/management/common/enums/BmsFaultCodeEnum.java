package com.xyy.ebike.management.common.enums;

import lombok.Getter;

@Getter
public enum BmsFaultCodeEnum {
    SHORT_CIRCUIT("00", "短路保护"),
    CELL_UNDERVOLTAGE("01", "单芯欠压保护"),
    CELL_OVERVOLTAGE("02", "单芯过压保护"),
    DISCHARGE_OVER_CURRENT("03", "放电过流保护"),
    CHARGE_OVER_CURRENT("04", "充电过流保护"),
    LOW_TEMPERATURE("05", "低温保护"),
    OVER_TEMPERATURE("06", "过温保护"),
    STATUS_ABNORMAL("07", "状态异常保护"),
    MOS_ABNORMAL("08", "MOS异常"),
    TOTAL_VOLTAGE_OVERVOLTAGE("09", "总电压过压保护"),
    TOTAL_VOLTAGE_UNDERVOLTAGE("10", "总电压欠压保护"),
    CELL_VOLTAGE_DIFF_TOO_LARGE("11", "单芯间压差过大"),
    NONE("000", "无");

    private final String code;
    private final String description;

    BmsFaultCodeEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }


    public static String getDescriptionByCode(String code) {
        for (BmsFaultCodeEnum faultCode : BmsFaultCodeEnum.values()) {
            if (faultCode.getCode().equals(code)) {
                return faultCode.getDescription();
            }
        }
        return "未知故障代码";
    }
}
