package com.xyy.ebike.management.api.co;


import lombok.Data;

import java.util.List;

/**
 * @author JIA BOYAN
 * @date 2025/7/24
 * 电池换电远程控制命令
 */
@Data
public class BatterySwapCabinetRemoteControlCmd {
    private Integer msgType = 500;

    private String cabinetNo;

    private String devId;


    List<BatSwapCabParamCmd>paramList;

    private String txnNo;

}
