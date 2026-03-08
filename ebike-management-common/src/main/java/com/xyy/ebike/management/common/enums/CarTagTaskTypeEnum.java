package com.xyy.ebike.management.common.enums;

/**
 * 导出任务状态字典
 *
 * @author wxd
 * @date 2021-10-13 16:40
 */
public enum CarTagTaskTypeEnum {

    //     *     ALARM = 1  # 巡检任务
    //     *     MOVE = 2  # 挪车任务
    //     *     CHANGE_BATTERY = 3  # 换电任务
    //     *     FIX = 4  # 维修任务
    ALARM(1, "巡检任务"),
    MOVE(2, "挪车任务"),
    CHANGE_BATTERY(3, "换电任务"),
    FIX(4, "维修任务"),
    ;

    private Integer code;

    private String des;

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

    CarTagTaskTypeEnum(Integer code, String des) {
        this.code = code;
        this.des = des;
    }
}
