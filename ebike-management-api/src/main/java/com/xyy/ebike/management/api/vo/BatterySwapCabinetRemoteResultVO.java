package com.xyy.ebike.management.api.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BatterySwapCabinetRemoteResultVO {

    private Integer id;

    private String devId;

    private Integer doorId;

    private String controlId;

    private String userId;

    private Integer result;

    private String value;

    private String batSn;

    private Integer spec;

    private Integer returnDoorId;

    private String returnBatSn;

    private Integer returnBatSoc;

    private Integer takeDoorId;

    private String takeBatSn;

    private Integer takeBatSoc;

    private Integer elTime;

    private String log;

    private String txnNo;

    private String op;

    private Integer errorCode;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime operateTime;
}
