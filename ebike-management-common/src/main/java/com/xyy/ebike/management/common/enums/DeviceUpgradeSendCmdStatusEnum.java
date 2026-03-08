package com.xyy.ebike.management.common.enums;

/**
 * @author liu'li'yi
 * @description 是否发送过升级命令 0 未发送 1 发送成功 2 发送失败
 * @date 2021/12/7 11:20
 */
public enum DeviceUpgradeSendCmdStatusEnum {
    UNSENT(0, "未发送"),

    SENT_SUCCESS(1, "发送成功"),

    SENT_FAIL(2, "发送失败")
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

    DeviceUpgradeSendCmdStatusEnum(Integer code, String des) {
        this.code = code;
        this.des = des;
    }

    public static String getDes(int code) {
        DeviceUpgradeSendCmdStatusEnum[] codes = DeviceUpgradeSendCmdStatusEnum.values();
        for (DeviceUpgradeSendCmdStatusEnum nenum : codes) {
            if (nenum.getCode().equals(code)) {
                return nenum.getDes();
            }
        }
        return null;
    }

    public static Integer getCode(String des) {
        DeviceUpgradeSendCmdStatusEnum[] codes = DeviceUpgradeSendCmdStatusEnum.values();
        for (DeviceUpgradeSendCmdStatusEnum nenum : codes) {
            if (nenum.getDes().equals(des)) {
                return nenum.getCode();
            }
        }
        return null;
    }
}
