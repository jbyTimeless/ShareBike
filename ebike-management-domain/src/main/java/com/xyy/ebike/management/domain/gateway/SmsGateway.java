package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.SmsSendEntity;

/**
 * 短信服务
 *
 * @author wxd
 * @date 2021-11-02 16:01
 */
public interface SmsGateway {
    /**
     * 发送短信
     *
     * @param smsSendEntity 入参
     * @return 返回
     */
    Boolean send(SmsSendEntity smsSendEntity);
}
