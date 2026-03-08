package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.strategy;

import com.xyy.ebike.management.domain.entity.SmsEntity;

/**
 * 远程短信服务
 *
 * @author wxd
 * @date 2021-11-02 16:14
 */
public interface SmsSendStrategy {

    String type();

    /**
     * 短信远程服务
     *
     * @param smsEntity 入参
     * @return 结果
     */
    Boolean send(SmsEntity smsEntity);
}
