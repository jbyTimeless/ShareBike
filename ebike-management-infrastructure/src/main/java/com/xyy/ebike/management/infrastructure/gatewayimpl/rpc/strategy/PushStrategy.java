package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.strategy;

import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.jpush.dto.PushDto;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/29 19:15
 */
public interface PushStrategy {
    /**
     * 根据别名推送至所有平台
     */
    Boolean sendByAlias(PushDto dto);
}
