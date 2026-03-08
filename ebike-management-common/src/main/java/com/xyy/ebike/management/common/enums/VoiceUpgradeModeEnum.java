package com.xyy.ebike.management.common.enums;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/10 14:27
 */
public enum VoiceUpgradeModeEnum {
    NOT_UPGRADE_IMEI(0, "未定制过设备"),

    ALL_IMEI(1, "全量设备"),

    IMEI_LIST(2, "指定imei列表"),

    ;

    private Integer code;

    private String des;

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getDes() {
        return des;
    }

    public void setDes(String des) {
        this.des = des;
    }

    VoiceUpgradeModeEnum(Integer code, String des) {
        this.code = code;
        this.des = des;
    }

    public static String getDes(int code) {
        VoiceUpgradeModeEnum[] codes = VoiceUpgradeModeEnum.values();
        for (VoiceUpgradeModeEnum nenum : codes) {
            if (nenum.getCode().equals(code)) {
                return nenum.getDes();
            }
        }
        return null;
    }

    public static Integer getCode(String des) {
        VoiceUpgradeModeEnum[] codes = VoiceUpgradeModeEnum.values();
        for (VoiceUpgradeModeEnum nenum : codes) {
            if (nenum.getDes().equals(des)) {
                return nenum.getCode();
            }
        }
        return null;
    }
}
