package com.xyy.ebike.management.common.enums;

/**
 * account账户权限枚举
 *
 * @createTime 2021年09月08日 11:00:00
 */
public enum AuthStatusEnum {
    UN_REGISTER(0, "主账户未开户"),
    REGISTER(1, "主账户完成注册"),
    AUTHENTICATION(2, "主账户登录"),
    ILLEGAL_SUB_ACCOUNT(3, "没有权限的子账户"),
    LEGAL_SUB_ACCOUNT(4, "有权限的子账户"),
    SUB_ACCOUNT_UN_REGISTER(5, "子账户未开户"),
    SUB_ACCOUNT_REGISTER(6, "子账户完成注册"),
    ;
    private Integer code;
    private String msg;

    AuthStatusEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
