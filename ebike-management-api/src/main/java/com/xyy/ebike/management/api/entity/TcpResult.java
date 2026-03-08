package com.xyy.ebike.management.api.entity;

import lombok.Data;

import java.util.List;

/**
 * 从设备返回的信息
 * @author JIA BOYAN
 * date 2025/06/23
 */
@Data
public class TcpResult {

    private Integer msgType;

    private String devId;

    private int result;

    private List<ConfigQueryParam> configQueryList;

    private Long txnNo;
}
