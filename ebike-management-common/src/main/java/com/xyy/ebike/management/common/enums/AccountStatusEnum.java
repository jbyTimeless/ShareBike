package com.xyy.ebike.management.common.enums;

public enum AccountStatusEnum {
    APPLY(0, "申请开户"),
    UPLOAD(1, "上传资料"),
    SUCCESS(2, "成功"),
    FAIL(3, "失败"),
    ;
    private Integer code;
    private String msg;

    AccountStatusEnum(Integer code, String msg) {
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
