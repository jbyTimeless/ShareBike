package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.GoogleMapEntity;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GoogleMapGateway.java
 * @Description
 * @createTime 2021年12月30日 14:19:00
 */
public interface GoogleMapGateway {
    GoogleMapEntity getAddressByLocation(GoogleMapEntity entity);

    GoogleMapEntity getLocationByAddress(GoogleMapEntity entity);
}
