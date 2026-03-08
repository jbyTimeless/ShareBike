package com.xyy.ebike.management.api.co;

import com.xyy.ebike.management.api.entity.ConfigQueryParam;
import lombok.Data;

import java.util.List;

/**
 * @author JIA BOYAN
 * @date 2025/7/24
 * 换电柜配置查询命令
 */
@Data
public class ConfigQuery {
    private Integer msgType = 210;

    private List<ConfigQueryParam> paramList;

    private String devId;

    private String cabinetNo;


    private String txnNo;

}
