package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.dto.EmailCodeVerifyCmd;
import com.xyy.ebike.management.api.dto.EmailSendCodeCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.Valid;

/**
 * 发送邮件
 *
 * @author wxd
 * @date 2021/11/1 10:29
 */
@FeignClient(name = "ebike-management", contextId = "email")
public interface EmailApi {

    /**
     * 发送短信验证码
     *
     * @param cmd 入参
     * @return 出参
     */
    @PostMapping("email/code/send")
    Result<Boolean> send(@RequestBody @Valid EmailSendCodeCmd cmd);

    /**
     * 验证短信验证码
     *
     * @param cmd
     * @return
     */
    @PostMapping("email/code/verify")
    Result<Boolean> verify(@RequestBody @Valid EmailCodeVerifyCmd cmd);

}
