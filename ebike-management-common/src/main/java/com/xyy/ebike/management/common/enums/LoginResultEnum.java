package com.xyy.ebike.management.common.enums;

/**
 * 登录状态枚举
 *
 * @author wxd
 * @date 2021/11/1 14:04
 */
public enum LoginResultEnum {
    //
    SUCCESS(0, "登录成功"),

    FAIL(1, "登录失败");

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

    LoginResultEnum(Integer code, String des) {
        this.code = code;
        this.des = des;
    }

    public static String getDes(int code) {
        LoginResultEnum[] codes = LoginResultEnum.values();
        for (LoginResultEnum nenum : codes) {
            if (nenum.getCode().equals(code)) {
                return nenum.getDes();
            }
        }
        return null;
    }

    public static Integer getCode(String des) {
        LoginResultEnum[] codes = LoginResultEnum.values();
        for (LoginResultEnum nenum : codes) {
            if (nenum.getDes().equals(des)) {
                return nenum.getCode();
            }
        }
        return null;
    }
}
