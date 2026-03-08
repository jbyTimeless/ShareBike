package com.xyy.ebike.management.common.enums;

/**
 * @Description 分类 用于给前端区分二维码
 * @Author 余孛
 * @Date 2022/5/23 16:01
 */
public enum ComponentClassifyEnglishEnum {

    BATTERY("battery", "电池"),
    OTHER("other", "其它"),
    RFID("rfid", "rfid"),
    ;

    private String code;

    private String msg;

    ComponentClassifyEnglishEnum(String code, String msg) {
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

    public String getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
