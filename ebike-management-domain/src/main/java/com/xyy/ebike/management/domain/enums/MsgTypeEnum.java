package com.xyy.ebike.management.domain.enums;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/1 14:04
 */
public enum MsgTypeEnum {

    AUTH_CODE(0, "验证码"),

    FROZEN_DEPOSIT(1, "冻结诚信金"),

    OPERATION_BLACK_LIST(2, "运维举报-拉黑名单"),

    ALARM(3, "警告"),

    CAR_STOP(4, "临时停车/自动还车"),

    USE_CAR_AUTH(5, "用车认证"),

    ACTIVITY(6, "营销活动奖励"),

    CHANGE_AUTH(7, "实名换绑认证"),

    DISTRIBUTE_TASK(8, "运维任务创建时"),

    PENALTY(9, "举报-罚金"),

    TICKET(10, "异议工单费用审核"),

    INVOICE(11, "发票申请"),

    TICKET_V2(12, "异议工单费用审核v2"),

    RETURN_CHECK(13, "还车审核"),

    RETURN_POINT(14, "停车点申请审核"),

    UNPAID_ORDERS(15, "未支付订单通知"),

    BLACK_LIST(16, "黑名单"),
    CREDIT_SCORE_NOTIFICATION(18, "信用分通知"),
    LONG_ORDER_SMS_REMINDER(19, "超长订单短信提醒"),
    CREDIT_SCORE_ADD(21, "信用分加分"),
    CREDIT_SCORE_REDUCE(22, "信用分减分"),
    RESET_PASSWORD(23, "重置密码"),
    ABNORMAL_ALARM(24, "异常告警"),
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

    MsgTypeEnum(Integer code, String des) {
        this.code = code;
        this.des = des;
    }

    public static String getDes(int code) {
        MsgTypeEnum[] codes = MsgTypeEnum.values();
        for (MsgTypeEnum nenum : codes) {
            if (nenum.getCode().equals(code)) {
                return nenum.getDes();
            }
        }
        return null;
    }

    public static Integer getCode(String des) {
        MsgTypeEnum[] codes = MsgTypeEnum.values();
        for (MsgTypeEnum nenum : codes) {
            if (nenum.getDes().equals(des)) {
                return nenum.getCode();
            }
        }
        return null;
    }
}
