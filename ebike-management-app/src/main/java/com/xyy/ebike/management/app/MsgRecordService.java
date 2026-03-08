package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.MsgRecordCO;
import com.xyy.ebike.management.api.clientobject.MsgRecordCountCO;
import com.xyy.ebike.management.api.query.JudgeIsReadMsgQuery;
import com.xyy.ebike.management.api.query.MsgRecordPageQuery;

/**
 * <p>
 * 消息流水表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-27
 */
public interface MsgRecordService {

    /**
     * 获取消息记录分页列表
     * @param Query
     * @return
     */
    PageDTO<MsgRecordCO> getPageList(MsgRecordPageQuery Query);

    /**
     * 根据消息记录id获取消息详情
     * @param id
     * @return
     */
    MsgRecordCO getById(Long id);

    /**
     * 判断是否还有未读消息
     * @param query
     * @return
     */
    MsgRecordCountCO judgeIsHaveNoReadMsg(JudgeIsReadMsgQuery query);

}
