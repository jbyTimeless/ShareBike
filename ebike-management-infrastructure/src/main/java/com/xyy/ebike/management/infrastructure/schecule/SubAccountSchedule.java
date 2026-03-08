package com.xyy.ebike.management.infrastructure.schecule;

import com.xyy.ebike.management.domain.gateway.refresh.SubAccountManager;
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
public class SubAccountSchedule {

    @Autowired
    private SubAccountManager subAccountManager;

    @Scheduled(cron = "0 */1 * * * ?")
    public void schedule() {
        subAccountManager.refresh();
    }
}
