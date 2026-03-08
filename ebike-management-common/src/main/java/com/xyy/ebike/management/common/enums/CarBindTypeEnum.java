package com.xyy.ebike.management.common.enums;

/**
 * 车辆绑定状态
 *
 * @author wxd
 * @date 2021-11-25 09:51
 */
public enum CarBindTypeEnum implements CodeEnum {
    //
    UN_BIND(0, "解绑"),
    BIND(1, "绑定"),
    ;
    private Integer code;
    private String msg;

    CarBindTypeEnum(Integer code, String msg) {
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
