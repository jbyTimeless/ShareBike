package com.xyy.ebike.management.job.handler;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.dto.CommandContext;
import com.xyy.ebike.management.app.BatteryService;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.UUID;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/8/31 11:26
 */
@Component
public class BatteryReqXxJob {

    @Resource
    private BatteryService batteryService;

    @XxlJob("ztBatterySubscribeJobHandler")
    public void ztBatterySubscribeJobHandler() {
        getParam();
        try {
            batteryService.ztBatterySubscribe();
        }finally {
            CommandContextHolder.clearContext();
        }
    }

    private void getParam(){
        CommandContext commandContext = new CommandContext();
        commandContext.setTraceId(UUID.randomUUID().toString());
        commandContext.setTenantId("1");
        commandContext.setPin("@XxlJob");
        CommandContextHolder.setCommandContext(commandContext);
    }

}
