package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.notification;

import com.alibaba.fastjson.JSONObject;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.domain.entity.SmsEntity;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.strategy.SmsSendStrategy;
import com.xyy.exception.BizException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

/**
 * 调用通知服务发短信
 *
 * @author wxd
 * @date 2022-07-25 15:45
 */
@Service
@RefreshScope
@Slf4j
public class NotificationSmsStrategyImpl implements SmsSendStrategy {


    @Resource
    private RestTemplate restTemplate;

    @Value("${xyy.sms.notification.url}")
    private String url;

    @Value("${xyy.sms.enabled}")
    private boolean enabled;

    @Value("${xyy.sms.notification.secret}")
    private String secret;

    @Override
    public String type() {
        return "notification";
    }

    @Override
    public Boolean send(SmsEntity smsEntity) {
        log.debug("通知服务开始...");
        if (!enabled) {
            log.debug("短信开关未打开，不实际发送短信");
        }
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set("Content-type", "application/json");
        // 将参数转换成map放入params
        if (!smsEntity.getTemplateParam().isEmpty()) {
            HashMap<String, String> params = new HashMap<>();
            for (Map.Entry<String, Object> entry : smsEntity.getTemplateParam().entrySet()) {
                params.put(entry.getKey(), entry.getValue() == null ? "" : entry.getValue().toString());
            }
            smsEntity.setParams(params);
        }
        smsEntity.setSource("saas");
        smsEntity.setSecret(secret);
        HttpEntity<Object> requestEntity = new HttpEntity<>(JSONObject.toJSON(smsEntity), httpHeaders);
        Result result = ResultHelper.success(null);
        if (enabled) {
            log.debug("调用通知服务...{}",JSONObject.toJSON(smsEntity));
            result = restTemplate.exchange(url, HttpMethod.POST, requestEntity, Result.class).getBody();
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
