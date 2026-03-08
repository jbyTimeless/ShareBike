package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.dto.GoogleMapCmd;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GoogleMapService.java
 * @Description
 * @createTime 2021年12月30日 14:10:00
 */
public interface GoogleMapService {
    GoogleMapCmd getAddressByLocation(GoogleMapCmd cmd);

    GoogleMapCmd getLocationByAddress(GoogleMapCmd cmd);
}
