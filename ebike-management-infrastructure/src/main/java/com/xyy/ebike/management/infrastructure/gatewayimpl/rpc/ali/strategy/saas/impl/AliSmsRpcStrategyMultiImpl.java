package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.ali.strategy.saas.impl;

import com.alibaba.fastjson.JSONObject;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.domain.entity.SmsEntity;
import com.xyy.ebike.management.domain.entity.TenantMultiServerEntity;
import com.xyy.ebike.management.domain.gateway.refresh.TenantMultiServerManager;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.ali.strategy.AliSmsRpcStrategy;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;

/**
 * 远程短信服务
 *
 * @author wxd
 * @date 2021-11-02 16:16
 */
@Slf4j
@Component
@RefreshScope
public class AliSmsRpcStrategyMultiImpl implements AliSmsRpcStrategy {

    @Resource
    private TenantMultiServerManager tenantMultiServerManager;

    @Resource
    private RestTemplate restTemplate;

    @Value("${xyy.sms.ali.url}")
    private String url;

    @Value("${xyy.sms.enabled}")
    private boolean enabled;

    @Override
    public String type() {
        return "aliMulti";
    }

    @JProfiler
    @Override
    public Boolean send(SmsEntity smsEntity) {
        log.debug("阿里云短信服务开始(中台发送)...");
        if(!enabled){
            log.debug("短信开关未打开，不实际发送短信");
        }
        log.debug("get tenant multi server key and secret");
        TenantMultiServerEntity entity = tenantMultiServerManager.getTenantMulti(CommandContextHolder.getTenantId());
        if (entity == null){
            throw new BizException(ManagementMsgCode.MULTI_SERVER_CONFIG_MISSING);
        }
        log.debug("config value:{}",JSONObject.toJSONString(entity));
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set("Content-type", "application/json");
        httpHeaders.set("appkey", entity.getMultiServerApiKey());
        httpHeaders.set("appSecret", entity.getMultiServerApiSecret());
        httpHeaders.set("customerId", entity.getCustomerId());

        HttpEntity<Object> requestEntity = new HttpEntity<>(JSONObject.toJSONString(smsEntity), httpHeaders);
        Result result = ResultHelper.success(null);
        if (enabled) {
            log.debug("调用中台【阿里云】验证码服务...");
            try {
                ResponseEntity<String> exchange = restTemplate.postForEntity(url, requestEntity, String.class);
                result = ConvertorHelper.copyProperties(exchange.getBody(),Result.class);
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        if (result.isSuccess()) {
            log.debug("短信发送成功");
            return true;
        } else {
            log.error("短信发送失败：{}", result.getMsg());
            throw new BizException(ManagementMsgCode.SMS_SEND_ERROR);
        }
    }
}
