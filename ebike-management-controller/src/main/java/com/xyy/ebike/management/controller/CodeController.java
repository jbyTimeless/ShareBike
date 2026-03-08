package com.xyy.ebike.management.controller;

import com.xyy.common.utils.Assert;
import com.xyy.common.utils.ResultHelper;
import com.xyy.common.utils.ValidUtils;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.CodeApi;
import com.xyy.ebike.management.api.dto.CodeVerifyCmd;
import com.xyy.ebike.management.api.dto.SmsSendCodeCmd;
import com.xyy.ebike.management.app.CodeService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;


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
public class CodeController implements CodeApi {

    @Resource
    private CodeService codeService;

    @JProfiler
    @Override
    public Result<Boolean> send(SmsSendCodeCmd cmd) {
        Assert.isTrue(ValidUtils.validPhone(cmd.getPhone()), ManagementMsgCode.LOGIN_PHONE_ERROR);
        return ResultHelper.success(codeService.sendMessageCode(cmd));
    }

    @JProfiler
    @Override
    public Result<Boolean> verify(CodeVerifyCmd cmd) {
        return ResultHelper.success(codeService.verifyMessageCode(cmd));
    }
}
