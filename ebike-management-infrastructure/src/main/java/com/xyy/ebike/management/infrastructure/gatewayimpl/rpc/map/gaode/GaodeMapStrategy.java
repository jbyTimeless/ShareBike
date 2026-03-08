package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.gaode;

import com.xyy.ebike.management.domain.entity.GaodeMapEntity;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GaodeMapStrategy.java
 * @Description
 * @createTime 2021年12月30日 10:20:00
 */
public interface GaodeMapStrategy {
    GaodeMapEntity getAddressByLocation(GaodeMapEntity entity);

    GaodeMapEntity getLocationByAddress(GaodeMapEntity entity);
}
