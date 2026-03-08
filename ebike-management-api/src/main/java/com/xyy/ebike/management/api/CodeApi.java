package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.dto.CodeVerifyCmd;
import com.xyy.ebike.management.api.dto.SmsSendCodeCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.Valid;

/**
 * 发送短信
 *
 * @author wxd
 * @date 2021/11/1 10:29
 */
@FeignClient(name = "ebike-management", contextId = "code")
public interface CodeApi {

    /**
     * 发送短信验证码
     *
     * @param cmd 入参
     * @return 出参
     */
    @PostMapping("code/send")
    Result<Boolean> send(@RequestBody @Valid SmsSendCodeCmd cmd);

    /**
     * 验证短信验证码
     *
     * @param cmd
     * @return
     */
    @PostMapping("code/verify")
    Result<Boolean> verify(@RequestBody @Valid CodeVerifyCmd cmd);

}
