package com.xyy.ebike.management.common.enums;

/**
 * @author liu'li'yi
 * @description 升级方式 0: 路径升级 1：指定imei升级
 * @date 2021/12/7 11:46
 */
public enum DeviceUpgradeModeEnum {

    URL_UPGRADE(0, "路径升级"),

    IMEI_UPGRADE(1, "指定imei升级")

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

    DeviceUpgradeModeEnum(Integer code, String des) {
        this.code = code;
        this.des = des;
    }

    public static String getDes(int code) {
        DeviceUpgradeModeEnum[] codes = DeviceUpgradeModeEnum.values();
        for (DeviceUpgradeModeEnum nenum : codes) {
            if (nenum.getCode().equals(code)) {
                return nenum.getDes();
            }
        }
        return null;
    }

    public static Integer getCode(String des) {
        DeviceUpgradeModeEnum[] codes = DeviceUpgradeModeEnum.values();
        for (DeviceUpgradeModeEnum nenum : codes) {
            if (nenum.getDes().equals(des)) {
                return nenum.getCode();
            }
        }
        return null;
    }
}
