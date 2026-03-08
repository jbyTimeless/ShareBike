package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.dto.SmsSendCmd;
import com.xyy.ebike.management.app.SmsService;
import com.xyy.ebike.management.common.manager.AsyncManager;
import com.xyy.ebike.management.domain.entity.SmsSendEntity;
import com.xyy.ebike.management.domain.factory.AsyncFactory;
import com.xyy.ebike.management.domain.gateway.SmsGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * 短信服务
 *
 * @author wxd
 * @date 2021-11-02 15:58
 */
@Service
public class SmsServiceImpl implements SmsService {


    @Resource
    private SmsGateway smsGateway;

    @JProfiler
    @Override
    public Boolean send(SmsSendCmd cmd) {
        AsyncManager.me().execute(AsyncFactory.sendSmsAsync(ConvertorHelper.copyProperties(cmd, SmsSendEntity.class), CommandContextHolder.getCommandContext()));
        return true;
    }

}
