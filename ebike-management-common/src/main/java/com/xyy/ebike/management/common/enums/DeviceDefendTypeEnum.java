package com.xyy.ebike.management.common.enums;

/**
 * 车辆设防状态
 *
 * @author wxd
 * @date 2021-11-25 09:51
 */
public enum DeviceDefendTypeEnum implements CodeEnum {
    //
    UN_DEFEND(0, "撤防"),
    DEFEND(1, "设防"),
    ;
    private Integer code;
    private String msg;

    DeviceDefendTypeEnum(Integer code, String msg) {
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
