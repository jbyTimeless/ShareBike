package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.xyy.common.utils.JsonUtils;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.CommandContext;
import com.xyy.dto.Result;
import com.xyy.ebike.management.domain.entity.TenantEntity;
import com.xyy.ebike.management.domain.gateway.TenantGateway;
import com.xyy.ebike.management.domain.gateway.XxJobGateway;
import com.xxl.job.admin.api.JobGroupApi;
import com.xxl.job.admin.api.JobInfoApi;
import com.xxl.job.admin.constant.*;
import com.xxl.job.admin.model.cmd.JobGroupCmd;
import com.xxl.job.admin.model.cmd.JobInfoCmd;
import com.xxl.job.admin.util.CronUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.UUID;


/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/8/1 16:42
 */
@Slf4j
@Service
public class XxJobGatewayImpl implements XxJobGateway {

    @Resource
    private JobInfoApi jobInfoApi;

    @Resource
    private JobGroupApi jobGroupApi;

    @Resource
    private TenantGateway tenantGateway;

    @Value("${spring.application.name}")
    private String appName;

    private final static String DEVICE_UPGRADE_JOB_HANDLER = "deviceUpgradeJobHandler";
    private final static String VOICE_UPGRADE_JOB_HANDLER = "voiceUpgradeJobHandler";
    private final static String FENCE_UPGRADE_JOB_HANDLER = "fenceUpgradeJobHandler";

    @Override
    public void deviceUpgradeJobHandlerCreate(){
        CommandContext commandContext = new CommandContext();
        JobGroupCmd jobGroupCmd = new JobGroupCmd();
        jobGroupCmd.setAppName(appName);
        commandContext.setPin("@deviceUpgrade");
        commandContext.setTraceId(UUID.randomUUID().toString());
        jobGroupCmd.setCommandContext(commandContext);
        int jobGroupId = ResultHelper.getResultData(jobGroupApi.detail(jobGroupCmd)).getId();
        // 查询所有租户
        List<TenantEntity> tenants = tenantGateway.selectAllList();
        for (TenantEntity tenant : tenants) {
            commandContext.setTenantId(tenant.getTenantId());
            commandContext.setTraceId(UUID.randomUUID().toString());
            String param = JsonUtils.toJson(commandContext);
            log.info("create device upgrade job：{}", param);
            JobInfoCmd jobInfoCmd = new JobInfoCmd();
            jobInfoCmd.setJobGroup(jobGroupId)
                    .setJobDesc("device_upgrade_"+tenant.getTenantId())
                    .setAuthor(appName)
                    .setScheduleType(ScheduleType.CRON)
                    .setScheduleConf(CronUtils.getCron(getNextDate()))
                    .setExecutorParam(param)
                    .setGlueType(GlueType.BEAN).setExecutorHandler(DEVICE_UPGRADE_JOB_HANDLER).setExecutorRouteStrategy(RouteStrategy.RANDOM).setMisfireStrategy(MisfireStrategy.DO_NOTHING)
                    .setExecutorBlockStrategy(BlockStrategy.SERIAL_EXECUTION).setExecutorTimeout(0).setExecutorFailRetryCount(3)
                    .setTriggerStatus(1)
                    .setCommandContext(commandContext);
            Result<String> add = jobInfoApi.add(jobInfoCmd);
            log.info("create device upgrade job success：{} - {}", param, add);
        }
    }

    @Override
    public void voiceUpgradeJobHandlerCreate(){
        CommandContext commandContext = new CommandContext();
        JobGroupCmd jobGroupCmd = new JobGroupCmd();
        jobGroupCmd.setAppName(appName);
        commandContext.setPin("@voiceUpgrade");
        commandContext.setTraceId(UUID.randomUUID().toString());
        jobGroupCmd.setCommandContext(commandContext);
        int jobGroupId = ResultHelper.getResultData(jobGroupApi.detail(jobGroupCmd)).getId();
        // 查询所有租户
        List<TenantEntity> tenants = tenantGateway.selectAllList();
        for (TenantEntity tenant : tenants) {
            commandContext.setTenantId(tenant.getTenantId());
            commandContext.setTraceId(UUID.randomUUID().toString());
            String param = JsonUtils.toJson(commandContext);
            log.info("create voice upgrade job：{}", param);
            JobInfoCmd jobInfoCmd = new JobInfoCmd();
            jobInfoCmd.setJobGroup(jobGroupId)
                    .setJobDesc("voice_upgrade_"+tenant.getTenantId())
                    .setAuthor(appName)
                    .setScheduleType(ScheduleType.CRON)
                    .setScheduleConf(CronUtils.getCron(getNextDate()))
                    .setExecutorParam(param)
                    .setGlueType(GlueType.BEAN).setExecutorHandler(VOICE_UPGRADE_JOB_HANDLER).setExecutorRouteStrategy(RouteStrategy.RANDOM).setMisfireStrategy(MisfireStrategy.DO_NOTHING)
                    .setExecutorBlockStrategy(BlockStrategy.SERIAL_EXECUTION).setExecutorTimeout(0).setExecutorFailRetryCount(3)
                    .setTriggerStatus(1)
                    .setCommandContext(commandContext);
            Result<String> add = jobInfoApi.add(jobInfoCmd);
            log.info("create voice upgrade job success：{} - {}", param, add);
        }
    }

    @Override
    public void fenceUpgradeJobHandlerCreate(){
        CommandContext commandContext = new CommandContext();
        JobGroupCmd jobGroupCmd = new JobGroupCmd();
        jobGroupCmd.setAppName(appName);
        commandContext.setPin("@fenceUpgrade");
        commandContext.setTraceId(UUID.randomUUID().toString());
        jobGroupCmd.setCommandContext(commandContext);
        int jobGroupId = ResultHelper.getResultData(jobGroupApi.detail(jobGroupCmd)).getId();
        // 查询所有租户
        List<TenantEntity> tenants = tenantGateway.selectAllList();
        for (TenantEntity tenant : tenants) {
            commandContext.setTenantId(tenant.getTenantId());
            commandContext.setTraceId(UUID.randomUUID().toString());
            String param = JsonUtils.toJson(commandContext);
            log.info("create fence upgrade job：{}", param);
            JobInfoCmd jobInfoCmd = new JobInfoCmd();
            jobInfoCmd.setJobGroup(jobGroupId)
                    .setJobDesc("fence_upgrade_"+tenant.getTenantId())
                    .setAuthor(appName)
                    .setScheduleType(ScheduleType.CRON)
                    .setScheduleConf(CronUtils.getCron(getNextDate()))
                    .setExecutorParam(param)
                    .setGlueType(GlueType.BEAN).setExecutorHandler(FENCE_UPGRADE_JOB_HANDLER).setExecutorRouteStrategy(RouteStrategy.RANDOM).setMisfireStrategy(MisfireStrategy.DO_NOTHING)
                    .setExecutorBlockStrategy(BlockStrategy.SERIAL_EXECUTION).setExecutorTimeout(0).setExecutorFailRetryCount(3)
                    .setTriggerStatus(1)
                    .setCommandContext(commandContext);
            Result<String> add = jobInfoApi.add(jobInfoCmd);
            log.info("create fence upgrade job success：{} - {}", param, add);
        }
    }

    /**
     * 获取次日00:00时间
     * @return
     */
    private static Date getNextDate() {
        Calendar ca=Calendar.getInstance();
        ca.set(Calendar.HOUR_OF_DAY, 0);
        ca.set(Calendar.MINUTE, 0);
        ca.set(Calendar.SECOND, 0);
        ca.set(Calendar.MILLISECOND, 0);
        ca.add(Calendar.DAY_OF_MONTH, 1);
        return ca.getTime();
    }


}
