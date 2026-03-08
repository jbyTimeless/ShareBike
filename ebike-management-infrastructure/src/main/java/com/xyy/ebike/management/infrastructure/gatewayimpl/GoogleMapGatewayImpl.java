package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.xyy.ebike.management.domain.entity.GoogleMapEntity;
import com.xyy.ebike.management.domain.gateway.GoogleMapGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.google.GoogleMapStrategy;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GoogleMapGatewayImpl.java
 * @Description
 * @createTime 2021年12月30日 14:21:00
 */
@Service
public class GoogleMapGatewayImpl implements GoogleMapGateway {
    @Resource
    private GoogleMapStrategy googleMapStrategy;
    @JProfiler
    @Override
    public GoogleMapEntity getAddressByLocation(GoogleMapEntity entity) {
        return googleMapStrategy.getAddressByLocation(entity);
    }

    @JProfiler
    @Override
    public GoogleMapEntity getLocationByAddress(GoogleMapEntity entity) {
        return googleMapStrategy.getLocationByAddress(entity);
    }
}
