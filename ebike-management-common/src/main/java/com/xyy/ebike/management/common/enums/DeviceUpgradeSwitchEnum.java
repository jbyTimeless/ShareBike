package com.xyy.ebike.management.common.enums;

/**
 * @author liu'li'yi
 * @description 升级事务开关 0 关闭 1 开启
 * @date 2021/12/7 11:42
 */
public enum DeviceUpgradeSwitchEnum {
    CLOSE(0, "关闭"),

    OPEN(1, "开启")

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

    DeviceUpgradeSwitchEnum(Integer code, String des) {
        this.code = code;
        this.des = des;
    }

    public static String getDes(int code) {
        DeviceUpgradeSwitchEnum[] codes = DeviceUpgradeSwitchEnum.values();
        for (DeviceUpgradeSwitchEnum nenum : codes) {
            if (nenum.getCode().equals(code)) {
                return nenum.getDes();
            }
        }
        return null;
    }

    public static Integer getCode(String des) {
        DeviceUpgradeSwitchEnum[] codes = DeviceUpgradeSwitchEnum.values();
        for (DeviceUpgradeSwitchEnum nenum : codes) {
            if (nenum.getDes().equals(des)) {
                return nenum.getCode();
            }
        }
        return null;
    }
}
