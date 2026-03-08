package com.xyy.ebike.management.infrastructure.schecule;

import com.xyy.ebike.management.domain.gateway.refresh.TenantBatteryServerManager;
import lombok.extern.slf4j.Slf4j;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/8/30 16:48
 */
@Slf4j
//@Component
public class TenantBatteryServerSchedule {

    //@Resource
    private TenantBatteryServerManager tenantBatteryServerManager;

    //@Scheduled(cron = "0 */5 * * * ?")
    public void schedule(){
        tenantBatteryServerManager.refresh();
    }
}
