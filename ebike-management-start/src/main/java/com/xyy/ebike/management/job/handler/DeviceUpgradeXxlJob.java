package com.xyy.ebike.management.job.handler;

import com.alibaba.fastjson.JSONObject;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.dto.CommandContext;
import com.xyy.ebike.management.app.DeviceUpgradeService;
import com.xyy.ebike.management.app.GfenceUpgradeService;
import com.xyy.ebike.management.app.VoiceUpgradeService;
import com.xyy.ebike.management.domain.gateway.XxJobGateway;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2021/12/8 17:54
 */
@Component
public class DeviceUpgradeXxlJob {

    @Resource
    private DeviceUpgradeService deviceUpgradeService;

    @Resource
    private VoiceUpgradeService voiceUpgradeService;

    @Resource
    private GfenceUpgradeService gfenceUpgradeService;

    @Resource
    private XxJobGateway xxJobGateway;


    @XxlJob("deviceUpgradeJobHandlerCreate")
    public void upgradeJobHandlerCreate(){
        xxJobGateway.deviceUpgradeJobHandlerCreate();
    }

    @XxlJob("voiceUpgradeJobHandlerCreate")
    public void voiceJobHandlerCreate(){
        xxJobGateway.voiceUpgradeJobHandlerCreate();
    }

    @XxlJob("fenceUpgradeJobHandlerCreate")
    public void fenceJobHandlerCreate(){
        xxJobGateway.fenceUpgradeJobHandlerCreate();
    }

    @XxlJob("deviceUpgradeJobHandler")
    public void deviceUpgradeJobHandler() {
        String param = XxlJobHelper.getJobParam();
        CommandContext commandContext = JSONObject.parseObject(param,CommandContext.class);
        CommandContextHolder.setCommandContext(commandContext);
        try {
            deviceUpgradeService.upgradeScheduler();
        }finally {
            CommandContextHolder.clearContext();
        }
    }

    @XxlJob("voiceUpgradeJobHandler")
    public void voiceUpgradeJobHandler() {
        String param = XxlJobHelper.getJobParam();
        CommandContext commandContext = JSONObject.parseObject(param,CommandContext.class);
        CommandContextHolder.setCommandContext(commandContext);
        try {
            voiceUpgradeService.voiceUpgradeScheduler();
        }finally {
            CommandContextHolder.clearContext();
        }
    }

    @XxlJob("fenceUpgradeJobHandler")
    public void fenceUpgradeJobHandler() {
        String param = XxlJobHelper.getJobParam();
        CommandContext commandContext = JSONObject.parseObject(param,CommandContext.class);
        CommandContextHolder.setCommandContext(commandContext);
        try {
             gfenceUpgradeService.gfenceUpgradeScheduler();
        }finally {
            CommandContextHolder.clearContext();
        }
    }

}
