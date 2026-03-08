package com.xyy.ebike.management.api.co;

import lombok.Data;

/**
 * @author JIA BOYAN
 * @date 2025/7/24
 * 电池换电参数命令
 */
@Data
public class BatSwapCabParamCmd {

    //换电柜控制命令
    private String id;

    //控制类型，例如11表示取电池
    private String value;

    //本次扫码的用户ID号，电话号
    private String userId;

    private Integer doorId;

    //op,用于标识操作类型
    private String op;

    //套餐编码
    private Integer spec;
    //待退的电池编码
    private String batSn;

}
