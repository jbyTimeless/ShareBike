package com.xyy.ebike.management.app.impl;

import com.alibaba.fastjson.JSONObject;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.app.CodeService;
import com.xyy.ebike.management.app.EmailService;
import com.xyy.ebike.management.app.MsgTemplateService;
import com.xyy.ebike.management.app.SmsService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.constant.ManagementRedisKey;
import com.xyy.ebike.management.common.utils.DateUtils;
import com.xyy.ebike.management.common.utils.RandomUtils;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.redis.RedisMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/10/31 10:37 下午
 */
@Slf4j
@Service
@RefreshScope
public class CodeServiceImpl implements CodeService {

    @Autowired
    private RedisMapper redisMapper;

    @Autowired
    private SmsService smsService;

    @Autowired
    private EmailService emailService;

    @Value("${ebike.management.messageCodeLength:6}")
    private Integer messageCodeLength;

    @Autowired
    private MsgTemplateService msgTemplateService;

    /**
     * 设置默认验证码
     */
    @Value("${xyy.sms.enabled}")
    private boolean enabled;

    /**
     * IOS审核手机号
     */
    @Value("${xyy.test.phone:+86-18668146987}")
    private List<String> testUser;

    /**
     * ios审核固定验证码
     */
    @Value("${xyy.test.code:864983}")
    private String testCode;

    @Value("${xyy.test.enabled:false}")
    private boolean isEnabledTest;

    /**
     * 白名单，固定符合固定验证码规则
     */
    @Value("${xyy.white.phone:+86-18668146987}")
    private List<String> whiteList;

    @Value("${xyy.white.enabled:false}")
    private boolean isEnabledwhite;

    @Value("${xyy.sms.code.expire:10}")
    private int expireTime;

    @JProfiler
    @Override
    public boolean sendMessageCode(SmsSendCodeCmd sendCodeCmd) {
        return sendCode(sendCodeCmd.getPhone(), sendCodeCmd.getScene(), 0);
    }

    @JProfiler
    @Override
    public boolean verifyMessageCode(CodeVerifyCmd cmd) {
        // 获取缓存中的 短信验证码
        return verifyCode(cmd.getPhone(), cmd.getCode(), cmd.getScene(), cmd.getCleanCache());
    }


    @JProfiler
    @Override
    public Boolean sendEmailCode(EmailSendCodeCmd cmd) {
        return sendCode(cmd.getEmail(), cmd.getScene(), 1);
    }

    @JProfiler
    @Override
    public Boolean verifyEmailCode(EmailCodeVerifyCmd cmd) {
        return verifyCode(cmd.getEmail(), cmd.getCode(), cmd.getScene(), cmd.getCleanCache());
    }

    /**
     * 发送验证码
     *
     * @param phone 入参
     * @param code  验证码值
     */
    private void sendMessageCode(String phone, String code) {
        SmsSendCmd smsSendCmd = new SmsSendCmd();
        smsSendCmd.setPhone(phone);
        try {
            smsSendCmd.setId(msgTemplateService.getDetail(0, 2).getId());
        } catch (Exception e) {
            throw new BizException(ManagementMsgCode.SMS_CODE_TEMPLATE_NOT_EXIST);
        }
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("code", code);
        smsSendCmd.setTemplateParams(jsonObject);
        smsService.send(smsSendCmd);
    }

    /**
     * 验证码校验
     *
     * @param receive    接收方
     * @param code       验证码
     * @param scene      场景
     * @param cleanCache 是否清除缓存
     * @return 是否校验通过
     */
    private boolean verifyCode(String receive, String code, String scene, boolean cleanCache) {
        String key = ManagementRedisKey.MESSAGE_CODE.format(receive + "_" + scene + "_" + CommandContextHolder.getCommandContext().getTenantId());
        String cachedMessageCode = this.redisMapper.get(key);

        // 缓存验证码 和 入参验证码 等值判断
        boolean verify = StringUtils.equals(cachedMessageCode, code);
        if (verify && cleanCache) {
            if (expireTime == -1) {
                this.redisMapper.delete(key);
            } else {
                redisMapper.expire(key, expireTime, TimeUnit.SECONDS);
            }
        }
        if (!verify) {
            log.error("验证码验证失败");
        }
        return verify;
    }

    private boolean sendCode(String receive, String scene, int type) {
        if (StringUtils.isBlank(receive)) {
            return false;
        }
        //第一步： 生成随机验证码
        String randomNumbers = getSmsCode(receive);
        boolean isTestUser = testUser.stream().anyMatch(phone -> phone.equalsIgnoreCase(receive));
        boolean isWhiteUser = whiteList.stream().anyMatch(phone -> phone.equalsIgnoreCase(receive));
        if (isTestUser) {
            randomNumbers = testCode;
        }
        /**
         * 短信开启，非测试账号 非白名单账号，才发送短信
         */
        if (enabled && (!isEnabledTest || !isTestUser) && (!isEnabledwhite || !isWhiteUser)) {
            randomNumbers = RandomUtils.randomNumbers(messageCodeLength);
            //第二步：发送验证码
            if (type == 0) {
                sendMessageCode(receive, randomNumbers);
            } else {
                sendEmailCode(receive, randomNumbers);
            }
        }

        //第三步： 将验证码缓存到 Redis
        String key = ManagementRedisKey.MESSAGE_CODE.format(receive + "_" + scene + "_" + CommandContextHolder.getCommandContext().getTenantId());
        long timeout = ManagementRedisKey.MESSAGE_CODE.getTimeout();
        TimeUnit timeUnit = ManagementRedisKey.MESSAGE_CODE.getTimeUnit();
        redisMapper.set(key, randomNumbers, timeout, timeUnit);
        log.info("发送验证码成功 phone={} messageCode={}", receive, randomNumbers);
        return true;
    }

    public static String getSmsCode(String phone) {
        String code = "";
        String now = DateUtils.getNow(DateTimeFormatter.ofPattern("yyyy-MM-ddHH"));
        code = now.substring(now.length() - 4) + phone.substring(phone.length() - 2);
        return code;
    }

    private void sendEmailCode(String receive, String randomNumbers) {
        EmailSendCmd emailSendCmd = new EmailSendCmd();
        emailService.send(emailSendCmd);
    }

}
