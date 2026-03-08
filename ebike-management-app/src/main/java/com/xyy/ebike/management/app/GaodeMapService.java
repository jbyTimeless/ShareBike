package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.dto.GaodeMapCmd;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GaodeMapService.java
 * @Description
 * @createTime 2021年12月30日 14:10:00
 */
public interface GaodeMapService {
    GaodeMapCmd getAddressByLocation(GaodeMapCmd cmd);

    GaodeMapCmd getLocationByAddress(GaodeMapCmd cmd);
}
