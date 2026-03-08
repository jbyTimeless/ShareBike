package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.xyy.ebike.management.domain.entity.GaodeMapEntity;
import com.xyy.ebike.management.domain.gateway.GaodeMapGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.gaode.GaodeMapStrategy;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GaodeMapGatewayImpl.java
 * @Description
 * @createTime 2021年12月30日 14:21:00
 */
@Service
public class GaodeMapGatewayImpl implements GaodeMapGateway {
    @Resource
    private GaodeMapStrategy gaodeMapStrategy;
    @Override
    public GaodeMapEntity getAddressByLocation(GaodeMapEntity entity) {
        return gaodeMapStrategy.getAddressByLocation(entity);
    }

    @JProfiler
    @Override
    public GaodeMapEntity getLocationByAddress(GaodeMapEntity entity) {
        return gaodeMapStrategy.getLocationByAddress(entity);
    }
}
