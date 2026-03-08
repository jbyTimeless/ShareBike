package com.xyy.ebike.management.common.enums;

/**
 * @Description 出入库操作类型
 * @Author 余孛
 * @Date 2022/5/7 14:56
 */
public enum OperationTypeEnum implements CodeEnum {

    OUT(1, "领用出库"),
    IN(2, "归还入库"),
    ;

    private Integer code;

    private String msg;

    OperationTypeEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public static String getMsg(int code) {
        for (OperationTypeEnum operationTypeEnum :  OperationTypeEnum.values()) {
            if (operationTypeEnum.getCode().equals(code)) {
                return operationTypeEnum.getMsg();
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
