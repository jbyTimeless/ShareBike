package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.dto.CodeVerifyCmd;
import com.xyy.ebike.management.api.dto.EmailCodeVerifyCmd;
import com.xyy.ebike.management.api.dto.EmailSendCodeCmd;
import com.xyy.ebike.management.api.dto.SmsSendCodeCmd;

/**
 * 验证码服务
 *
 * @author wxd
 * @date 2021年11月11日10:33:02
 */
public interface CodeService {

    /**
     * 发送短信验证码
     *
     * @param cmd 入参
     * @return 结果
     */
    boolean sendMessageCode(SmsSendCodeCmd cmd);

    /**
     * 验证短信验证码
     *
     * @param cmd
     * @return
     */
    boolean verifyMessageCode(CodeVerifyCmd cmd);

    /**
     * 发送邮箱验证码
     *
     * @param cmd 入参
     * @return 结果
     */
    Boolean sendEmailCode(EmailSendCodeCmd cmd);

    /**
     * 验证邮箱验证码
     *
     * @param cmd
     * @return
     */
    Boolean verifyEmailCode(EmailCodeVerifyCmd cmd);
}
