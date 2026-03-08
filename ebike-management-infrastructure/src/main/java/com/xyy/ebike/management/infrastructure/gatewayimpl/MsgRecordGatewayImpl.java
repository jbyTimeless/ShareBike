package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.CommandContext;
import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.MsgRecordEntity;
import com.xyy.ebike.management.domain.gateway.MsgRecordGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.BaseDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.MsgRecordDO;
import com.xyy.ebike.management.infrastructure.convertor.PageConvertorHelper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.MsgRecordMapper;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/8 14:52
 */
@Component
public class MsgRecordGatewayImpl implements MsgRecordGateway {

    @Autowired
    private MsgRecordMapper msgRecordMapper;

    @JProfiler
    @Override
    public Integer create(MsgRecordEntity entity) {
        return msgRecordMapper.insert(ConvertorHelper.copyProperties(entity, MsgRecordDO.class));
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.MSG_RECORD_PAGE)
    public PageDTO<MsgRecordEntity> getPageList(PageQuery query) {
        MsgRecordEntity entity = ConvertorHelper.copyProperties(query, MsgRecordEntity.class);
        CommandContext commandContext = CommandContextHolder.getCommandContext();
        // 组装查询数据
        LambdaQueryWrapper<MsgRecordDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(MsgRecordDO::getReceivePin, commandContext.getPin())
                .eq(MsgRecordDO::getIzSuccess,true)
                .in(MsgRecordDO::getMsgType, entity.getMsgTypes()).orderByDesc(BaseDO::getCreatedAt);
        // 分页参数
        Page page = new Page(query.getPageNum(), query.getPageSize());
        Page<MsgRecordDO> recordDOPage = msgRecordMapper.selectPage(page, queryWrapper);
        return PageConvertorHelper.convert(recordDOPage, MsgRecordEntity.class);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.MSG_RECORD_DETAILS_BY_ID)
    public MsgRecordEntity getById(Long id) {
        MsgRecordDO recordDO = msgRecordMapper.selectById(id);
        //查询后做已读操作
        if (StringUtils.isNotNull(recordDO)) {
            recordDO.setIzRead(true);
            msgRecordMapper.updateById(recordDO);
        }
        return ConvertorHelper.copyProperties(recordDO, MsgRecordEntity.class);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.MSG_RECORD_HAS_READ)
    public MsgRecordEntity judgeIsHaveNoReadMsg(Integer[] msgTypes) {
        String receivePin = CommandContextHolder.getPin();
        List<MsgRecordDO> doList = msgRecordMapper.selectList(new LambdaQueryWrapper<MsgRecordDO>()
                .eq(MsgRecordDO::getReceivePin, receivePin).eq(MsgRecordDO::getIzSuccess,true)
                .eq(MsgRecordDO::getIzRead, false).in(MsgRecordDO::getMsgType, msgTypes));
        MsgRecordEntity recordEntity = new MsgRecordEntity();
        recordEntity.setCount(doList.size());
        return recordEntity;
    }
}
