package com.xyy.ebike.management.common.enums;

/**
 * APP数据权限视图类型枚举
 *
 * @author wxd
 * @date 2021年11月22日11:55:16
 */
public enum BusAppConfigTypeEnum implements CodeEnum {
    //
    MOVE_CAR(1, "挪车"),
    CHANGE_BATTERY(2, "换电"),
    ;
    private Integer code;
    private String msg;

    BusAppConfigTypeEnum(Integer code, String msg) {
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
