package com.xyy.ebike.management.api.co;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Package com.xyy.ebattery.tcp.api.co
 * @Author AeroX
 * @Date 2025/6/17上午11:07
 */
@Data
public abstract class BaseCo {
    private Integer msgType;
    private String devId;
    private String txnNo;

    private Long time;
}
