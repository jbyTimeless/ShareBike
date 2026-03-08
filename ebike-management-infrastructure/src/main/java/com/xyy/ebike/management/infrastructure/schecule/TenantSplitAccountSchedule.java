package com.xyy.ebike.management.infrastructure.schecule;

import com.xyy.ebike.management.domain.gateway.refresh.TenantSplitConfigManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/21 23:52
 */
@Slf4j
@Component
public class TenantSplitAccountSchedule {

    @Autowired
    private TenantSplitConfigManager tenantSplitConfigManager;

    @Scheduled(cron = "0 */5 * * * ?")
    public void schedule() {
        tenantSplitConfigManager.refresh();
    }
}
