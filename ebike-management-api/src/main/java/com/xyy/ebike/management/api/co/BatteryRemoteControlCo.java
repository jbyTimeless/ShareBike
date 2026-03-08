package com.xyy.ebike.management.api.co;

import com.xyy.ebike.management.api.entity.RemoteParam;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @Package com.xyy.ebattery.tcp.api.co
 * @Author AeroX
 * @Date 2025/6/17上午11:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class BatteryRemoteControlCo extends BaseCo {
    List<RemoteParam>paramList;
}
