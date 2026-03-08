package com.xyy.ebike.management.common.enums;

/**
 * @Description 资产位置
 * @Author 余孛
 * @Date 2022/5/7 16:37
 */
public enum StockStateEnum implements CodeEnum{

    IN(1, "在库"),
    OUT(2, "离库"),
    ;

    private Integer code;

    private String msg;

    StockStateEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public static String getMsg(int code) {
        for (StockStateEnum stockStateEnum :  StockStateEnum.values()) {
            if (stockStateEnum.getCode().equals(code)) {
                return stockStateEnum.getMsg();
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
