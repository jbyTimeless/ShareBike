package com.xyy.ebike.management.common.enums;

/**
 * @author liu'li'yi
 * @description 升级状态 0 未返回 1：成功 2：失败 3已取消
 * @date 2021/12/7 11:40
 */
public enum DeviceUpgradeStatusEnum {
    NOT_RETURN(0, "未返回"),

    SUCCESS(1, "成功"),

    FAIL(2, "失败"),

    CANCELED(3, "已取消"),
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

    DeviceUpgradeStatusEnum(Integer code, String des) {
        this.code = code;
        this.des = des;
    }

    public static String getDes(int code) {
        DeviceUpgradeStatusEnum[] codes = DeviceUpgradeStatusEnum.values();
        for (DeviceUpgradeStatusEnum nenum : codes) {
            if (nenum.getCode().equals(code)) {
                return nenum.getDes();
            }
        }
        return null;
    }

    public static Integer getCode(String des) {
        DeviceUpgradeStatusEnum[] codes = DeviceUpgradeStatusEnum.values();
        for (DeviceUpgradeStatusEnum nenum : codes) {
            if (nenum.getDes().equals(des)) {
                return nenum.getCode();
            }
        }
        return null;
    }
}
