package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.alibaba.fastjson.JSONObject;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.enums.SendMsgTypeEnum;
import com.xyy.ebike.management.common.utils.MsgFormatUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.SmsEntity;
import com.xyy.ebike.management.domain.entity.SmsSendEntity;
import com.xyy.ebike.management.domain.gateway.SmsGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.MsgRecordDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.MsgTemplateDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.MsgRecordMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.MsgTemplateMapper;
import com.xyy.ebike.management.infrastructure.strategy.SendSmsContext;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * 短信服务
 *
 * @author wxd
 * @date 2021-11-02 16:03
 */
@Service
@RefreshScope
public class SmsGatewayImpl implements SmsGateway {

    @Resource
    private MsgTemplateMapper msgTemplateMapper;

    @Resource
    private MsgRecordMapper msgRecordMapper;

    @Resource
    private SendSmsContext sendSmsContext;

    @Value("${xyy.sms.strategy:ali}")
    private String strategy;


    @JProfiler
    @Override
    public Boolean send(SmsSendEntity smsSendEntity) {
        // 模板校验
        MsgTemplateDO msgTemplateDO = msgTemplateMapper.selectById(smsSendEntity.getId());
        if (StringUtils.isNull(msgTemplateDO)) {
            throw new BizException(ManagementMsgCode.SMS_TEMPLATE_ID_ERROR);
        }
        JSONObject templateParams = JSONObject.parseObject(msgTemplateDO.getTemplateParams());
        for (String s : templateParams.keySet()) {
            if (!smsSendEntity.getTemplateParams().keySet().contains(s)) {
                throw new BizException(ManagementMsgCode.SMS_TEMPLATE_PARAM_ERROR);
            }
            if (StringUtils.isBlank(smsSendEntity.getTemplateParams().getString(s))) {
                throw new BizException(ManagementMsgCode.SMS_TEMPLATE_PARAM_ERROR);
            }
        }
        // 签名
        String signName = "【xyy】";
        String content = msgTemplateDO.getContent();
        content = MsgFormatUtils.parse(content, smsSendEntity.getTemplateParams());
        // 准备入参
        SmsEntity smsEntity = new SmsEntity();
        smsEntity.setTenantId(CommandContextHolder.getTenantId());
        smsEntity.setSource(CommandContextHolder.getCommandContext().getSource());
        smsEntity.setTraceId(CommandContextHolder.getCommandContext().getTraceId());
        smsEntity.setPhone(smsSendEntity.getPhone()).setTemplateCode(msgTemplateDO.getTemplateCode())
                .setTemplateParam(smsSendEntity.getTemplateParams()).setSignName(msgTemplateDO.getSignName())
                .setCustomerId(msgTemplateDO.getTenantId()).setCustomerName(CommandContextHolder.getTenantId())
                .setMsg(signName + content).setType(strategy);
        Boolean iz_success = sendSmsContext.handle(smsEntity);
        // 记录日志
        MsgRecordDO msgRecordDO = new MsgRecordDO();
        msgRecordDO.setMsgTemplateId(smsSendEntity.getId());
        msgRecordDO.setSourceType("test");
        msgRecordDO.setMsgType(SendMsgTypeEnum.SMS.getCode());
        msgRecordDO.setTopic(msgTemplateDO.getName());
        msgRecordDO.setTemplateParams(JSONObject.toJSONString(smsSendEntity.getTemplateParams()));
        msgRecordDO.setSendTime(LocalDateTime.now());
        msgRecordDO.setContent(content);
        msgRecordDO.setReceivePin(smsSendEntity.getPhone());
        msgRecordDO.setIzSuccess(iz_success);
        msgRecordMapper.insert(msgRecordDO);
        if (!iz_success) {
            throw new BizException(ManagementMsgCode.SMS_SEND_ERROR);
        }
        return true;
    }
}
