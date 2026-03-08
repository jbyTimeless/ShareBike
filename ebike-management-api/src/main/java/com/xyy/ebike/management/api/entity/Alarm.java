package com.xyy.ebike.management.api.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Alarm {
    //sign_id
    private String signalId;
    private Long alarmTime;
    private String alarmDesc;
    private Integer alarmFlag;

    private String doorId;
    private String batteryId;
}
