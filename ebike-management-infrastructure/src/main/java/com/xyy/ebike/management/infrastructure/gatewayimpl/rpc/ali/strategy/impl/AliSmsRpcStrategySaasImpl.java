package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.ali.strategy.impl;

import com.alibaba.fastjson.JSONObject;
import com.aliyuncs.CommonRequest;
import com.aliyuncs.CommonResponse;
import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.IAcsClient;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.exceptions.ServerException;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.profile.DefaultProfile;
import com.xyy.ebike.management.domain.entity.SmsEntity;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.ali.strategy.AliSmsRpcStrategy;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

/**
 * 远程短信服务
 *
 * @author wxd
 * @date 2021-11-02 16:16
 */
@Slf4j
@Component
@RefreshScope
public class AliSmsRpcStrategySaasImpl implements AliSmsRpcStrategy {

    static final String product = "Dysmsapi";               // 产品名称:云通信短信API产品,开发者无需替换
    static final String domain = "dysmsapi.aliyuncs.com";   // 产品域名,开发者无需替换

    @Value("${xyy.sms.ali.accessKeyId}")
    private String accessKeyId;

    @Value("${xyy.sms.ali.accessKeySecret}")
    private String accessKeySecret;

    @Value("${xyy.sms.enabled}")
    private Boolean enabled;

    @Override
    public String type() {
        return "ali";
    }

    @JProfiler
    @Override
    public Boolean send(SmsEntity smsEntity) {
        log.info("阿里云短信服务开始(直接发送)...");
        if (!enabled) {
            log.info("短信开关未打开，不实际发送短信");
        }
        if (!enabled) {
            return true;
        }
        log.info("调用【阿里云】验证码服务...");
        DefaultProfile profile = DefaultProfile.getProfile("cn-hangzhou", accessKeyId, accessKeySecret);//自己账号的AccessKey信息
        IAcsClient client = new DefaultAcsClient(profile);

        CommonRequest request = new CommonRequest();
        request.setSysMethod(MethodType.POST);
        request.setSysDomain(domain);//短信服务的服务接入地址
        request.setSysAction("SendSms");//API的名称
        request.setSysVersion("2017-05-25");//API的版本号
        request.putQueryParameter("PhoneNumbers", smsEntity.getPhone());//接收短信的手机号码
        request.putQueryParameter("SignName", smsEntity.getSignName());//短信签名名称
        request.putQueryParameter("TemplateCode", smsEntity.getTemplateCode());//短信模板ID
        request.putQueryParameter("TemplateParam", smsEntity.getTemplateParam().toJSONString());//短信模板变量对应的实际值
        try {
            CommonResponse response = client.getCommonResponse(request);
            log.info("--【阿里云】::response:{}", JSONObject.toJSONString(response));
        } catch (ServerException e) {
            log.info("调用【阿里云】验证码服务错误...", e);
            e.printStackTrace();
        } catch (ClientException e) {
            log.info("调用【阿里云】验证码服务客户端错误...", e);
            e.printStackTrace();
        }
        return true;
    }
}
