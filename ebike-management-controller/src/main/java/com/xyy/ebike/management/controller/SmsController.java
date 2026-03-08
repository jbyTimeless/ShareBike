package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.SmsApi;
import com.xyy.ebike.management.api.dto.SmsSendCmd;
import com.xyy.ebike.management.app.SmsService;


import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 发送短信
 *
 * @author wxd
 * @date 2021-11-02 15:56
 */
@RestController
@Slf4j
public class SmsController implements SmsApi {

    @Resource
    private SmsService smsService;



    @JProfiler
    @Override
    public Result<Boolean> send(SmsSendCmd cmd) {
        return ResultHelper.success(smsService.send(cmd));
    }

}
