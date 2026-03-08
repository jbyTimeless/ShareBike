package com.xyy.ebike.management.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BatterySwapCabinetRemoteParam {
    //信号量id
    private String id;
    //参数值
    private String value;

    private String doorId;

    private String batteryId;

    private Integer voltage;

    private Integer scanBattery;

    private String userId;
}
