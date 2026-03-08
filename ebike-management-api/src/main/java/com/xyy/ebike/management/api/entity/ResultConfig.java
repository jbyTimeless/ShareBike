package com.xyy.ebike.management.api.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResultConfig {

    //sign_id
    private String signalId;
    private Long alarmTime;
    private String alarmDesc;
    private Integer alarmFlag;
    private String doorId;
    private String batteryId;

    //param_value
    private String paramValue;


    private Integer voltage;

    private Integer scanBattery;

    private String userId;


    //属性表中的数值型
    private BigDecimal n_value;
    //属性表中的字符串型
    private String s_value;

}
