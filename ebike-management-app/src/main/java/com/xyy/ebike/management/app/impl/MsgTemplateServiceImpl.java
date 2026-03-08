package com.xyy.ebike.management.app.impl;

import com.alibaba.fastjson.JSONObject;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.clientobject.MsgTemplateCO;
import com.xyy.ebike.management.api.clientobject.SendModeEnableCo;
import com.xyy.ebike.management.api.dto.MsgSendCmd;
import com.xyy.ebike.management.api.dto.MsgTemplateCmd;
import com.xyy.ebike.management.api.query.MsgTemplateQuery;
import com.xyy.ebike.management.app.MsgTemplateService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.manager.AsyncManager;
import com.xyy.ebike.management.common.utils.MsgFormatUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.entity.MsgTemplateEntity;
import com.xyy.ebike.management.domain.entity.ReceivedUserEntity;
import com.xyy.ebike.management.domain.factory.AsyncFactory;
import com.xyy.ebike.management.domain.gateway.MsgRecordGateway;
import com.xyy.ebike.management.domain.gateway.MsgTemplateGateway;
import com.xyy.ebike.management.domain.gateway.PushGateway;
import com.xyy.ebike.management.domain.gateway.SmsGateway;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 消息模板表 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-27
 */
@Service
@Slf4j
public class MsgTemplateServiceImpl implements MsgTemplateService {

    @Autowired
    private MsgTemplateGateway msgTemplateGateway;

    @Autowired
    private MsgRecordGateway msgRecordGateway;

    @Autowired
    private SmsGateway smsGateway;

    @Resource
    private PushGateway pushGateway;

    @JProfiler
    @Override
    public Boolean create(MsgTemplateCmd cmd) {
        MsgTemplateEntity msgTemplateEntity = ConvertorHelper.copyProperties(cmd, MsgTemplateEntity.class);
        msgTemplateEntity.setTemplateParams(getContentParams(cmd.getContent()));
        return msgTemplateGateway.create(msgTemplateEntity);
    }

    @JProfiler
    @Override
    public Integer update(MsgTemplateCmd cmd) {
        MsgTemplateEntity msgTemplateEntity = ConvertorHelper.copyProperties(cmd, MsgTemplateEntity.class);
        msgTemplateEntity.setTemplateParams(getContentParams(cmd.getContent()));
        return msgTemplateGateway.update(msgTemplateEntity);
    }

    @JProfiler
    @Override
    public List<MsgTemplateCO> getList(MsgTemplateQuery query) {
        return ConvertorHelper.convert(msgTemplateGateway.getList(), MsgTemplateCO.class);
    }

    @JProfiler
    @Override
    public MsgTemplateCO getDetail(Integer type, Integer mode) {
        return ConvertorHelper.copyProperties(msgTemplateGateway.getDetail(type, mode), MsgTemplateCO.class);
    }

    @JProfiler
    @Override
    public Boolean sendMsg(MsgSendCmd cmd) {
        // 获取短信模板
        for (int i = 0; i < cmd.getRemindTypes().length; i++) {
            MsgTemplateEntity msgTemplateDO = msgTemplateGateway.getDetail(cmd.getType(), cmd.getRemindTypes()[i]);
            if (StringUtils.isNull(msgTemplateDO)) {
                throw new BizException(ManagementMsgCode.SMS_TEMPLATE_ID_ERROR);
            }
        }
        List<ReceivedUserEntity> receivedUserEntities = ConvertorHelper.convert(cmd.getReceivedUser(), ReceivedUserEntity.class);
        // 异步调用
        AsyncManager.me().execute(AsyncFactory.sendMsg(cmd.getType(), cmd.getRemindTypes(), receivedUserEntities, CommandContextHolder.getCommandContext()));
        return true;
    }

    @Override
    public SendModeEnableCo getSendMode(Integer type) {
        if (StringUtils.isNull(type)){
            throw new BizException(ManagementMsgCode.PARAM_MISS);
        }
        List<MsgTemplateEntity> list = msgTemplateGateway.getByType(type);
        SendModeEnableCo sendModeEnableCo = new SendModeEnableCo();
        for (MsgTemplateEntity m: list) {
            if (m.getMode() == 1 && m.getVersion() > 0 && StringUtils.isNotEmpty(m.getContent()) ) {
                sendModeEnableCo.setIzSys(true);
            }
            if (m.getMode() == 2 && m.getVersion() > 0 && StringUtils.isNotEmpty(m.getContent())
                    && StringUtils.isNotEmpty(m.getSignName()) && StringUtils.isNotEmpty(m.getTemplateCode())) {
                sendModeEnableCo.setIzSms(true);
            }
            if (m.getMode() == 3 && m.getVersion() > 0 && StringUtils.isNotEmpty(m.getContent()) ) {
                sendModeEnableCo.setIzApp(true);
            }
        }
        return sendModeEnableCo;
    }

    /**
     * 获取消息内的占位字符
     *
     * @param Content 消息
     * @return
     */
    private String getContentParams(String Content) {
        JSONObject templateParams = new JSONObject();
        List<String> params = MsgFormatUtils.getContentParams(Content);
        for (String param : params) {
            templateParams.put(param, param);
        }
        return templateParams.toJSONString();
    }

}
