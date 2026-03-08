package com.xyy.ebike.management.common.enums;

/**
 * @Description 健康状态
 * @Author 余孛
 * @Date 2022/5/7 17:33
 */
public enum HealthStateEnum implements CodeEnum{

    NORMAL(0, "正常"),
    REPAIR(1, "建议维修"),
    ABANDON(2,"建议报废")
    ;

    private Integer code;

    private String msg;

    HealthStateEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public static String getMsg(int code) {
        for (HealthStateEnum healthStateEnum :  HealthStateEnum.values()) {
            if (healthStateEnum.getCode().equals(code)) {
                return healthStateEnum.getMsg();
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
