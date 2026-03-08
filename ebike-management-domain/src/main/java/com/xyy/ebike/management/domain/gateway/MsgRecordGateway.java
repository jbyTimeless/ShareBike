package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.domain.entity.MsgRecordEntity;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/8 14:52
 */
public interface MsgRecordGateway {

    /**
     * 新增消息记录
     * @param entity
     * @return
     */
    Integer create(MsgRecordEntity entity);

    /**
     * 获取消息记录分页列表
     * @param pageQuery
     * @return
     */
    PageDTO<MsgRecordEntity> getPageList(PageQuery pageQuery);

    /**
     * 根据消息记录id获取消息详情
     * @param id
     * @return
     */
    MsgRecordEntity getById(Long id);

    /**
     * 判断是否还有未读消息
     * @param msgTypes
     * @return
     */
    MsgRecordEntity judgeIsHaveNoReadMsg(Integer[] msgTypes);
}
