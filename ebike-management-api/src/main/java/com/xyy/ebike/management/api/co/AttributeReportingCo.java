package com.xyy.ebike.management.api.co;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @Package com.xyy.ebattery.tcp.api.co
 * @Author AeroX
 * @Date 2025/6/17上午11:12
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class AttributeReportingCo extends BaseCo {

    List<ConfigQueryCo> paramList;

    Long time;
}
