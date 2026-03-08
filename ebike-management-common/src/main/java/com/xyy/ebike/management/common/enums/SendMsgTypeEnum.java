package com.xyy.ebike.management.common.enums;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/1 14:04
 */
public enum SendMsgTypeEnum {

    SYS(1, "系统消息"),

    SMS(2, "短信消息"),

    APP(3, "app推送消息")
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

    SendMsgTypeEnum(Integer code, String des) {
        this.code = code;
        this.des = des;
    }

    public static String getDes(int code) {
        SendMsgTypeEnum[] codes = SendMsgTypeEnum.values();
        for (SendMsgTypeEnum nenum : codes) {
            if (nenum.getCode().equals(code)) {
                return nenum.getDes();
            }
        }
        return null;
    }

    public static Integer getCode(String des) {
        SendMsgTypeEnum[] codes = SendMsgTypeEnum.values();
        for (SendMsgTypeEnum nenum : codes) {
            if (nenum.getDes().equals(des)) {
                return nenum.getCode();
            }
        }
        return null;
    }
}
