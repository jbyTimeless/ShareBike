package com.xyy.ebike.management.common.enums;

/**
 * 员工操作日志枚举
 *
 * @author wxd
 * @date 2021-10-13 16:40
 */
public enum EmployeeOperationTypeEnum implements CodeEnum {
    START_CHANGE_ELECTRIC(1, "START_CHANGE_ELECTRIC","开始换电"),
    END_CHANGE_ELECTRIC(2, "END_CHANGE_ELECTRIC","结束换电"),
    AUTO_CHANGE_ELECTRIC(3, "AUTO_CHANGE_ELECTRIC","自动完成换电"),
    START_MOVE_ONE(4, "START_MOVE_ONE","单台挪车-开始挪车"),
    END_MOVE_ONE(5, "END_MOVE_ONE","单台挪车-结束挪车"),
    START_MOVE_BATCH(6, "START_MOVE_BATCH","批量挪车-开始挪车"),
    END_MOVE_BATCH(7, "END_MOVE_BATCH","批量挪车-结束挪车"),
    QUERY_CAR(8, "QUERY_CAR","查询车辆"),
    PLAY_SEARCH_TONE(9, "PLAY_SEARCH_TONE","播放寻车音"),
    ELECTRIC_DOOR_OPEN(10, "ELECTRIC_DOOR_OPEN","电门开"),
    ELECTRIC_DOOR_CLOSE(11, "ELECTRIC_DOOR_CLOSE","电门关"),
    DEFENSE_OPEN(12, "DEFENSE_OPEN","防御开"),
    DEFENSE_CLOSE(13, "DEFENSE_CLOSE","防御关"),
    REAR_WHEEL_LOCK_OPEN(14, "REAR_WHEEL_LOCK_OPEN","后轮锁开"),
    REAR_WHEEL_LOCK_CLOSE(15, "REAR_WHEEL_LOCK_CLOSE","后轮锁关"),
    SADDLE_LOCK_OPEN(16, "SADDLE_LOCK_OPEN","鞍座锁开"),
    SADDLE_LOCK_CLOSE(17, "SADDLE_LOCK_CLOSE","鞍座锁关"),
    RESET(18, "RESET","复位"),
    CAR_BINDING(19, "CAR_BINDING","车辆绑定"),
    CAR_UNBINDING(20, "CAR_UNBINDING","车辆解绑"),
    GET_CAR_STATUS(21, "GET_CAR_STATUS","获取车辆状态"),
    DRIVING_CAR(22, "DRIVING_CAR","开车"),
    LOCK_CAR(23, "LOCK_CAR","锁车"),
    ON_LINE(24, "ON_LINE","上架"),
    OFF_LINE(25, "OFF_LINE","下架"),
    POLLING_TAKE_ORDER(26, "POLLING_TAKE_ORDER","巡检工单-接单"),
    POLLING_CHANGE_ELECTRIC(27,"POLLING_CHANGE_ELECTRIC", "巡检工单-换电"),
    POLLING_REPAIR_COMPLETE(28, "POLLING_REPAIR_COMPLETE","巡检工单-检修完成"),
    POLLING_BACK_INTO(29, "POLLING_BACK_INTO","巡检工单-拖回"),
    MAINTAIN_TAKE_ORDER(30,"MAINTAIN_TAKE_ORDER", "维修工单-接单"),
    MAINTAIN_CHANGE_ELECTRIC(31, "MAINTAIN_CHANGE_ELECTRIC","维修工单-换电"),
    MAINTAIN_REPAIR_COMPLETE(32, "MAINTAIN_REPAIR_COMPLETE","维修工单-检修完成"),
    MAINTAIN_BACK_INTO(33, "MAINTAIN_BACK_INTO","维修工单-拖回"),
    REPAIR(34, "REPAIR","报修"),
    ;

    private Integer code;

    private String des;

    private String type;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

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

    EmployeeOperationTypeEnum(Integer code, String type, String des) {
        this.code = code;
        this.type = type;
        this.des = des;
    }

    public static String getType(int code) {
        EmployeeOperationTypeEnum[] codes = EmployeeOperationTypeEnum.values();
        for (EmployeeOperationTypeEnum nenum : codes) {
            if (nenum.getCode().equals(code)) {
                return nenum.getType();
            }
        }
        return null;
    }
}
