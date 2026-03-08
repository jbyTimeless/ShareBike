package com.xyy.ebike.management.domain.gateway;


import com.xyy.ebike.management.domain.entity.GaodeMapEntity;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GaodeMapGateway.java
 * @Description
 * @createTime 2021年12月30日 14:14:00
 */
public interface GaodeMapGateway {
    GaodeMapEntity getAddressByLocation(GaodeMapEntity entity);

    GaodeMapEntity getLocationByAddress(GaodeMapEntity entity);
}
