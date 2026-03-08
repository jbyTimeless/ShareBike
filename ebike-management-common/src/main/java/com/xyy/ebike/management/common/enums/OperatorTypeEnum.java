package com.xyy.ebike.management.common.enums;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName BoolEnum.java
 * @Description
 * @createTime 2021年11月05日 10:42:00
 */
public enum OperatorTypeEnum implements CodeEnum {
    //
    OTHER(0, "其他"),
    MANAGE(1, "后台用户"),
    MOBILE(2, "手机用户"),
    ;
    private Integer code;
    private String msg;

    OperatorTypeEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    @Override
    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
