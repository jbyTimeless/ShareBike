package com.xyy.ebike.management.job.handler;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.dto.CommandContext;
import com.xyy.ebike.management.app.CarOperationNumService;
import com.xyy.ebike.management.app.CarStatisticsService;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.UUID;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/15 17:42
 */
@Component
public class CarStatisticsXxlJob {

    @Resource
    private CarOperationNumService carOperationNumService;

    @Resource
    private CarStatisticsService carStatisticsService;

    @XxlJob("carOperationNumJobHandler")
    public void carOperationNumJobHandler() {
        getParam();
        try {
            carOperationNumService.getCarNumScheduler();
        }finally {
            CommandContextHolder.clearContext();
        }
    }

    @XxlJob("carStatisticsJobHandler")
    public void carStatisticsJobHandler() {
        getParam();
        try {
            carStatisticsService.getCarNumScheduler();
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
