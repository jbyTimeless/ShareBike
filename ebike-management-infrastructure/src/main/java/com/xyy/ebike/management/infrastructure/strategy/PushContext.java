package com.xyy.ebike.management.infrastructure.strategy;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.PushEntity;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.jpush.dto.PushDto;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.jpush.strategy.JpushRpcStrategy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/30 10:43
 */
@Component
public class PushContext {

    @Resource
    private JpushRpcStrategy jpushRpcStrategy;

    public Boolean handle(PushEntity entity) {
        if (entity == null || StringUtils.isEmpty(entity.getUserId())) {
            return false;
        }
        PushDto pushDto = ConvertorHelper.copyProperties(entity,PushDto.class);
        return jpushRpcStrategy.sendByAlias(pushDto);
    }
}
