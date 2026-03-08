package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.MsgRecordCO;
import com.xyy.ebike.management.api.clientobject.MsgRecordCountCO;
import com.xyy.ebike.management.api.query.JudgeIsReadMsgQuery;
import com.xyy.ebike.management.api.query.MsgRecordPageQuery;
import com.xyy.ebike.management.app.MsgRecordService;
import com.xyy.ebike.management.domain.gateway.MsgRecordGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 消息流水表 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-27
 */
@Service
public class MsgRecordServiceImpl implements MsgRecordService {

    @Autowired
    private MsgRecordGateway msgRecordDataApi;

    @JProfiler
    @Override
    public PageDTO<MsgRecordCO> getPageList(MsgRecordPageQuery query) {
        return ConvertorHelper.convert(msgRecordDataApi.getPageList(query), MsgRecordCO.class);
    }

    @JProfiler
    @Override
    public MsgRecordCO getById(Long id) {
        return ConvertorHelper.copyProperties(msgRecordDataApi.getById(id), MsgRecordCO.class);
    }

    @JProfiler
    @Override
    public MsgRecordCountCO judgeIsHaveNoReadMsg(JudgeIsReadMsgQuery query) {
        return ConvertorHelper.copyProperties(msgRecordDataApi.judgeIsHaveNoReadMsg(query.getMsgTypes()), MsgRecordCountCO.class);
    }

}
