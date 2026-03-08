package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.jpush.strategy.saas.impl;

import com.alibaba.fastjson.JSONObject;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.jpush.dto.PushDto;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.jpush.strategy.JpushRpcStrategy;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/29 19:26
 */
@Slf4j
@Component
public class JpushSaasRpcStrategyImpl implements JpushRpcStrategy {

    @Resource
    private RestTemplate restTemplate;

    @Value("${xyy.push.url}")
    private String url;

    @Value("${xyy.push.enabled}")
    private boolean enabled;

    @JProfiler
    @Override
    public Boolean sendByAlias(PushDto dto) {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set("Content-type", "application/json");

        HttpEntity<Object> requestEntity = new HttpEntity<>(JSONObject.toJSON(dto), httpHeaders);
        Result result = ResultHelper.success(null);
        if (enabled) {
            log.info("sendByAlias...调用中台app推送服务...");
            result = restTemplate.exchange(url + "sendByAlias", HttpMethod.POST, requestEntity, Result.class).getBody();
        }
        if (result.isSuccess()) {
            log.info("sendByAlias...app推送成功");
            return true;
        } else {
            log.error("sendByAlias...app推送失败：{}", result.getMsg());
            throw new BizException(ManagementMsgCode.APP_PUSH_ERROR);
        }
    }
}
