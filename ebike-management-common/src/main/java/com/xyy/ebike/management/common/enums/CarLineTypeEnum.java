package com.xyy.ebike.management.common.enums;

/**
 * 车辆上下架状态
 *
 * @author wxd
 * @date 2021-11-25 09:51
 */
public enum CarLineTypeEnum implements CodeEnum {
    //
    OFF_LINE(0, "下架"),
    ON_LINE(1, "上架"),
    ;
    private Integer code;
    private String msg;

    CarLineTypeEnum(Integer code, String msg) {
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
