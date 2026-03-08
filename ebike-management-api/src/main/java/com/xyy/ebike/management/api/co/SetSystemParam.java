package com.xyy.ebike.management.api.co;

import lombok.Data;


/**
 * @author JIA BOYAN
 */
@Data
public class SetSystemParam {

    private String id;

    private Integer maxChgCurrent;

    private Integer overTemp;

    private Integer alarmTemp;

    private Integer doorNum;

    private Integer socThreshold;

    private Integer maxPower;

    private String qrCode;

    private String userId;
}
