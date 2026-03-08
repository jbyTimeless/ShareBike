package com.xyy.ebike.management.api.co;

import com.xyy.ebike.management.api.dto.BatterySwapCabinetRemoteParam;
import lombok.Data;

import java.util.List;

/**
 * @Author JIA BOYAN
 * @Date 2025/7/16
 */
@Data
public class BatterySwapCabinetRemoteControlCo extends BaseCo {
    List<BatterySwapCabinetRemoteParam>paramList;
}
