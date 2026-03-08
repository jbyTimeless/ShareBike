package com.xyy.ebike.management.api.co;


import lombok.Data;

import java.util.List;

/**
 * @author JIA BOYAN
 * @date 2025/7/24
 * 备份服务器参数
 */
@Data
public class BackupServerCmd {
    private Integer msgType = 500;

    private String devId;

    private String cabinetNo;


    List<BackupServerParam> paramList;

    private String txnNo;



}
