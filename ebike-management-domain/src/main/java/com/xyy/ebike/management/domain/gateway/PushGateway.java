package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.PushEntity;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/30 11:30
 */
public interface PushGateway {

    /**
     * 推送消息
     * @param entity
     * @return
     */
    Boolean push(PushEntity entity);
}
