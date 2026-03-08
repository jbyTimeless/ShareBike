package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.MsgTemplateEntity;
import com.xyy.ebike.management.domain.gateway.MsgTemplateGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.MsgTemplateDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.MsgTemplateMapper;
import com.xyy.exception.BizException;
import com.xyy.fastid.core.FastId;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/8 14:18
 */
@Component
public class MsgTemplateGatewayImpl implements MsgTemplateGateway {

    @Autowired
    private MsgTemplateMapper msgTemplateMapper;

    @Resource
    private FastId fastId;

    @JProfiler
    @Override
    public void installTemplate(String tenantId, String pin, String smsSignName) {
        List<MsgTemplateDO> doList = msgTemplateMapper.getTemplateByTenantId();
        if (doList.size() > 0) {
            for (MsgTemplateDO msg : doList) {
                msg.setSignName(smsSignName);
                msgTemplateMapper.insertTemplate(msg, tenantId, pin, fastId.nextId());
            }
        }
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.MSG_TEMPLATE_ADD)
    public Boolean create(MsgTemplateEntity entity) {
        checkTypeIsSame(entity.getType(), entity.getMode());
        int row = msgTemplateMapper.insert(ConvertorHelper.copyProperties(entity, MsgTemplateDO.class));
        return row > 0;
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.MSG_TEMPLATE_UPDATE)
    public Integer update(MsgTemplateEntity entity) {
        MsgTemplateDO msgTemplateDO = msgTemplateMapper.selectById(entity.getId());
        entity.setVersion(msgTemplateDO.getVersion());
        entity.setType(msgTemplateDO.getType());
        entity.setMode(msgTemplateDO.getMode());
        BeanUtils.copyProperties(entity, msgTemplateDO);
        return msgTemplateMapper.updateById(msgTemplateDO);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.MSG_TEMPLATE_LIST)
    public List<MsgTemplateEntity> getList() {
        return ConvertorHelper.convert(msgTemplateMapper.selectList(null), MsgTemplateEntity.class);
    }

    @JProfiler
    @Override
    public MsgTemplateEntity getDetail(Integer type, Integer mode) {
        return ConvertorHelper.copyProperties(msgTemplateMapper.selectOne(
                new LambdaQueryWrapper<MsgTemplateDO>().eq(MsgTemplateDO::getType, type).eq(MsgTemplateDO::getMode, mode)
        ), MsgTemplateEntity.class);
    }

    @JProfiler
    @Override
    public List<MsgTemplateEntity> getByType(Integer type) {
        return ConvertorHelper.convert(msgTemplateMapper.selectList(
                new LambdaQueryWrapper<MsgTemplateDO>().eq(MsgTemplateDO::getType, type)
        ), MsgTemplateEntity.class);
    }

    @JProfiler
    @Override
    public MsgTemplateEntity selectById(Long id) {
        return ConvertorHelper.copyProperties(msgTemplateMapper.selectById(id), MsgTemplateEntity.class);
    }

    private void checkTypeIsSame(Integer type, Integer mode) {
        MsgTemplateDO msgTemplateDO = msgTemplateMapper.selectOne(
                new LambdaQueryWrapper<MsgTemplateDO>().eq(MsgTemplateDO::getType, type).eq(MsgTemplateDO::getMode, mode)
        );
        if (StringUtils.isNotNull(msgTemplateDO)) {
            throw new BizException(ManagementMsgCode.MSG_TEMPLATE_TYPE_EXIST);
        }
    }

}
