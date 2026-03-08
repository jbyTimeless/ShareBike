package com.xyy.ebike.management.api.co;

import lombok.Data;

import java.util.List;

/**
 * @author JIA BOYAN
 */
@Data
public class BackupHeartCmd {
    private Integer msgType = 910;

    private String cabinetNo;

    private String devId;

    private List<BackupHeartParam> paramList;

    private String txnNo;
}
