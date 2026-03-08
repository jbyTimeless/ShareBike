package com.xyy.ebike.management.common.enums;

/**
 * 导出任务类型字典
 *
 * @author wxd
 * @date 2021-10-13 16:40
 */
public enum BillRecordTypeEnum {
    DEFUALT(1, "默认"),
    CAR(1000, "车辆列表"),
    USER(5, "用户列表"),
    ORDER(2, "订单列表"),
    INVOICE(1, "发票列表"),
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

    BillRecordTypeEnum(Integer code, String des) {
        this.code = code;
        this.des = des;
    }
}
