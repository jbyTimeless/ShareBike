package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.dto.GoogleMapCmd;
import com.xyy.ebike.management.app.GoogleMapService;
import com.xyy.ebike.management.domain.entity.GoogleMapEntity;
import com.xyy.ebike.management.domain.gateway.GoogleMapGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GoogleMapServiceImpl.java
 * @Description
 * @createTime 2021年12月30日 14:10:00
 */
@Service
public class GoogleMapServiceImpl implements GoogleMapService {
    @Resource
    private GoogleMapGateway googleMapGateway;

    @JProfiler
    @Override
    public GoogleMapCmd getAddressByLocation(GoogleMapCmd cmd) {
        return ConvertorHelper.copyProperties(googleMapGateway.getAddressByLocation(ConvertorHelper.copyProperties(cmd, GoogleMapEntity.class)), GoogleMapCmd.class);

    }

    @JProfiler
    @Override
    public GoogleMapCmd getLocationByAddress(GoogleMapCmd cmd) {
        return ConvertorHelper.copyProperties(googleMapGateway.getLocationByAddress(ConvertorHelper.copyProperties(cmd, GoogleMapEntity.class)), GoogleMapCmd.class);
    }
}
