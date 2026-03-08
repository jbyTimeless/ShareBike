package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.xyy.ebike.management.domain.entity.PushEntity;
import com.xyy.ebike.management.domain.gateway.PushGateway;
import com.xyy.ebike.management.infrastructure.strategy.PushContext;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/30 11:34
 */
@Service
public class PushGatewayImpl implements PushGateway {

    @Resource
    private PushContext pushContext;

    @JProfiler
    @Override
    public Boolean push(PushEntity entity) {
        return pushContext.handle(entity);
    }
}
