package com.xyy.ebike.management.common.enums;

/**
 * @Description 有无编码枚举
 * @Author 余孛
 * @Date 2022/5/26 14:21
 */
public enum ExistCodeEnum implements CodeEnum{
    NOT_EXISTS(0, "无编码"),
    EXISTS(1, "有编码")
    ;

    private Integer code;

    private String msg;

    ExistCodeEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public static String getMsg(int code) {
        for (ExistCodeEnum existCodeEnum :  ExistCodeEnum.values()) {
            if (existCodeEnum.getCode().equals(code)) {
                return existCodeEnum.getMsg();
            }
        }
        return null;
    }

    @Override
    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
