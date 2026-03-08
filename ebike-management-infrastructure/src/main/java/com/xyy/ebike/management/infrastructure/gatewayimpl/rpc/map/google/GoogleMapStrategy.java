package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.google;


import com.xyy.ebike.management.domain.entity.GoogleMapEntity;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GaodeMapStrategy.java
 * @Description
 * @createTime 2021年12月30日 10:20:00
 */
public interface GoogleMapStrategy {
    GoogleMapEntity getAddressByLocation(GoogleMapEntity entity);

    GoogleMapEntity getLocationByAddress(GoogleMapEntity entity);
}
