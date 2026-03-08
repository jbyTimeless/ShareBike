package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.dto.SmsSendCmd;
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
@FeignClient(name = "ebike-management", contextId = "sms")
public interface SmsApi {


    /**
     * 发送短信
     *
     * @param cmd 入参
     * @return 返回值
     */
    @PostMapping("sms/send")
    Result<Boolean> send(@RequestBody @Valid SmsSendCmd cmd);

}
