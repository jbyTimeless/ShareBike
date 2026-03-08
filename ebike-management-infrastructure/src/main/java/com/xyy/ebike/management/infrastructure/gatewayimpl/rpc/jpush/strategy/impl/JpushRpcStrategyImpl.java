package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.jpush.strategy.impl;

import cn.jiguang.common.resp.APIConnectionException;
import cn.jiguang.common.resp.APIRequestException;
import cn.jpush.api.JPushClient;
import cn.jpush.api.push.PushResult;
import cn.jpush.api.push.model.PushPayload;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.utils.JsonUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.jpush.dto.PushDto;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.jpush.strategy.JpushRpcStrategy;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.jpush.strategy.config.JPushConfig;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.jpush.util.JPushUtil;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/29 19:26
 */
@Slf4j
@Component
public class JpushRpcStrategyImpl implements JpushRpcStrategy {

    // 用户端
    public static final Integer USER_APP = 1;
    // 商家端
    public static final Integer CUSTOMER_APP = 2;

    @Resource
    private JPushConfig config;

    @Value("${xyy.push.enabled}")
    private boolean enabled;

    /**
     * 获取推送客户端
     *
     * @param appType
     * @return
     */
    public JPushClient getClient(Integer appType) {
        JPushClient client = null;
        if (USER_APP.equals(appType)) {
            client = new JPushClient(config.getPushUserSecret(), config.getPushUserKey());
        }
        if (CUSTOMER_APP.equals(appType)) {
            client = new JPushClient(config.getPushCustomerSecret(), config.getPushCustomerKey());
        }
        if (StringUtils.isNull(client)) {
            log.error("push appType error：param {appType} is null");
            throw new BizException(ManagementMsgCode.APP_PUSH_ERROR);
        }
        return client;
    }

    @JProfiler
    @Override
    public Boolean sendByAlias(PushDto dto) {
        log.info("JPush service start...");
        log.info("Do not through the service, directly push");
        if (!enabled) {
            return true;
        }
        log.info("call 【JPush】 push service...");
        PushPayload payload = JPushUtil.buildPushObjectAllPlatformAliasAlertWithTitle(dto.getUserId(), dto.getContent(), dto.getTitle(),
                dto.getTitle(), dto.getExtraObj(), config.getIsApnsProduction());
        return this.push(dto.getAppType(), payload);
    }

    /**
     * 发送推送
     *
     * @param payload 推送内容
     * @return
     */
    private boolean push(Integer appType, PushPayload payload) {
        Boolean flag = true;
        try {
            PushResult pushResult = getClient(appType).sendPush(payload);
            log.info("JPush response results：" + pushResult != null ? pushResult.toString() : "push content is null");

            final int code = 200;
            //存在有未登录用户错误码
            final int error_code = 1011;

            if (pushResult == null || code != pushResult.sendno) {
                if (error_code == pushResult.sendno) {
                    flag = false;
                    log.info("Select users to include users not activated by APP login");
                }
            }
            log.info("push result:{}", JsonUtils.toJson(pushResult));
        } catch (APIConnectionException e) {
            flag = false;
            log.error("When pushing a message,Abnormal Connection to a third party,Error cause:" + e.getMessage(), e);
        } catch (APIRequestException e) {
            flag = false;
            log.error("When pushing a message,Third-party response error,Error cause:" + e.getMessage(), e);
        }
        return flag;
    }
}
