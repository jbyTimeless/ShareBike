package com.xyy.ebike.management.api.co;

import lombok.Data;

import java.util.List;

/**
 * @author JIA BOYAN
 * @date 2025/7/24
 * OTA升级
 */
@Data
public class OTAUpgradeCmd {

    private Integer msgType = 800;

    private String cabinetNo;


    private String devId;

    List<OTAParam> paramList;

    private String txnNo;
}
