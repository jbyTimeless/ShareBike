package com.xyy.ebike.management.api.co;

import lombok.Data;

import java.util.List;

/**
 * @author JIA BOYAN
 */
@Data
public class SetSystemParamCmd {
    private Integer msgType = 500;

    private String cabinetNo;

    private String devId;

    private List<SetSystemParam> paramList;

    private String txnNo;
}
