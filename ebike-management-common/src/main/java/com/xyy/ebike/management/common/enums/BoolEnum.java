package com.xyy.ebike.management.common.enums;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName BoolEnum.java
 * @Description
 * @createTime 2021年11月05日 10:42:00
 */
public enum BoolEnum {
    TRUE(1, "是"),
    FALSE(0, "否"),
    ;
    private Integer code;
    private String msg;

    BoolEnum(Integer code, String msg) {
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
