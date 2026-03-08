package com.xyy.ebike.management.common.enums;

/**
 * @Description 配件类型
 * @Author 余孛
 * @Date 2022/5/11 17:11
 */
public enum ComponentClassifyEnum implements CodeEnum{

    BATTERY(1, "电池"),
    OTHER(2, "其它"),
    RFID(3,"RFID")
    ;

    private Integer code;

    private String msg;

    ComponentClassifyEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public static String getMsg(int code) {
        for (ComponentClassifyEnum classifyEnum :  ComponentClassifyEnum.values()) {
            if (classifyEnum.getCode().equals(code)) {
                return classifyEnum.getMsg();
            }
        }
        return null;
    }

    public static Boolean isContain(int code) {
        for (ComponentClassifyEnum classifyEnum :  ComponentClassifyEnum.values()) {
            if (classifyEnum.getCode().equals(code)) {
                return true;
            }
        }
        return false;
    }


    @Override
    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
