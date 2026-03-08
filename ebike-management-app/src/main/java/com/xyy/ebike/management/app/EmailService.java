package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.dto.EmailSendCmd;

/**
 * 邮箱服务
 *
 * @author wxd
 * @date 2021-11-02 15:58
 */
public interface EmailService {

    /**
     * 发送短信
     *
     * @param cmd 入参
     * @return 结果
     */
    Boolean send(EmailSendCmd cmd);

}
