package com.xyy.ebike.management.api.co;

import com.xyy.ebike.management.api.entity.ConfigQueryParam;
import lombok.Data;

import java.util.List;

/**
 * @Author JIA BOYAN
 * @Date 2025/7/18
 */
@Data
public class ConfigQueryCmd {
    private Integer msgType;

    private List<ConfigQueryParam> paramList;

    private String devId;

    private String txnNo;

    private Long time;
}
