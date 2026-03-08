package com.xyy.ebike.management.common.enums;

/**
 * 车辆状态
 *
 * @author wxd
 * @date 2021-10-13 16:40
 */
public enum CarStateEnum implements CodeEnum{
    //
    /**
     * 1 可骑行
     * 2 骑行中
     * 3 临停
     * 4 预约
     * 5 运维中
     */
    CAR_STATE_RIDING(2, "骑行中"),
    CAR_TEMP_PARKING(3, "临停"),
    CAR_STATE_HAS_SUBSCRIBE(4, "已预约"),
    ;

    private Integer code;

    private String des;

    @Override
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

    CarStateEnum(Integer code, String des) {
        this.code = code;
        this.des = des;
    }
}
