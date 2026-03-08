package com.xyy.ebike.management.app.gateway;



import com.xyy.ebike.management.api.co.CabResult;
import com.xyy.ebike.management.api.entity.Result;

import java.util.Map;

public interface DeviceTcpGateway {
    Result selectBatteryMegType(Map<String, Object> messageMap);

    CabResult selectBatterySwapCabinet(Map<String, Object> messageMap);

}
