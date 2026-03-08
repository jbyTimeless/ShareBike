package com.xyy.ebike.management.api.co;

import lombok.Data;


/**
 * @author JIA BOYAN
 */
@Data
public class BackupAttriCmd {

    private Integer msgType = 300;

    private String cabinetNo;

    private String devId;

    private String txnNo;
}
