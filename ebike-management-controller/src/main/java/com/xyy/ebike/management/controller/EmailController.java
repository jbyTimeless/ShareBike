package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.EmailApi;
import com.xyy.ebike.management.api.dto.EmailCodeVerifyCmd;
import com.xyy.ebike.management.api.dto.EmailSendCodeCmd;
import com.xyy.ebike.management.app.CodeService;


import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 验证码
 *
 * @author wxd
 * @date 2021-11-11 10:34
 */
@RestController
public class EmailController implements EmailApi {

    @Resource
    private CodeService codeService;

    @JProfiler
    @Override
    public Result<Boolean> send(EmailSendCodeCmd cmd) {
        return ResultHelper.success(codeService.sendEmailCode(cmd));
    }

    @JProfiler
    @Override
    public Result<Boolean> verify(EmailCodeVerifyCmd cmd) {
        return ResultHelper.success(codeService.verifyEmailCode(cmd));
    }
}
