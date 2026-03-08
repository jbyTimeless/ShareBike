package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.cl.strategy.impl;

import com.alibaba.fastjson.JSON;
import com.xyy.ebike.management.common.utils.JsonUtils;
import com.xyy.ebike.management.domain.entity.SmsEntity;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.cl.reponse.SmsSendResponse;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.cl.request.SmsSendRequest;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.cl.strategy.ClSmsRpcStrategy;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.cl.util.ChuangLanSmsUtil;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

/**
 * 远程短信服务-创蓝
 *
 * @author wxd
 * @date 2021-11-02 16:16
 */
@Slf4j
@Component
@RefreshScope
public class ClSmsRpcStrategySaasImpl implements ClSmsRpcStrategy {

    final private String sucCode = "0";

    @Value("${xyy.sms.cl.account}")
    private String account;

    @Value("${xyy.sms.cl.password}")
    private String password;

    @Value("${xyy.sms.cl.address}")
    private String address;

    @Value("${xyy.sms.enabled}")
    private boolean enabled;

    @Override
    public String type() {
        return "cl";
    }

    @JProfiler
    @Override
    public Boolean send(SmsEntity smsEntity) {
        log.info("蓝创短信服务开始(直接发送)...");
        if(!enabled){
            log.info("短信开关未打开，不实际发送短信");
        }
        if (!enabled) {
            return true;
        }
        log.info("调用【蓝创】验证码服务...");
        SmsSendRequest smsSingleRequest = new SmsSendRequest(account, password, smsEntity.getMsg(), smsEntity.getPhone(), "true");
        String requestJson = JsonUtils.toJson(smsSingleRequest);
        log.info("before request string is: {}", requestJson);
        String response = ChuangLanSmsUtil.sendSmsByPost(address, requestJson);
        log.info("response after request result is : {}", response);
        SmsSendResponse smsSingleResponse = JSON.parseObject(response, SmsSendResponse.class);
        log.info("response  toString is : {}", smsSingleResponse);
        if (sucCode.equals(smsSingleResponse.getCode())) {
            return true;
        } else {
            log.error("创蓝短信调用错误：{}", smsSingleResponse.getError());
            return false;
        }
    }
}
