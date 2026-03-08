package com.xyy.ebike.management.common.enums;

/**
 * 导出任务状态字典
 *
 * @author wxd
 * @date 2021-10-13 16:40
 */
public enum BillRecordStatusEnum {

    //
    DOING(0, "处理中"),
    SUCCESS(1, "成功"),
    FAIL(2, "失败"),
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

    BillRecordStatusEnum(Integer code, String des) {
        this.code = code;
        this.des = des;
    }
}
