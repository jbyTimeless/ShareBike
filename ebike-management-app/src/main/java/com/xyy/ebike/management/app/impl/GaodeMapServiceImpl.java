package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.dto.GaodeMapCmd;
import com.xyy.ebike.management.app.GaodeMapService;
import com.xyy.ebike.management.domain.entity.GaodeMapEntity;
import com.xyy.ebike.management.domain.gateway.GaodeMapGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GaodeMapServiceImpl.java
 * @Description
 * @createTime 2021年12月30日 14:10:00
 */
@Service
public class GaodeMapServiceImpl implements GaodeMapService {
    @Resource
    private GaodeMapGateway gaodeMapGateway;

    @Override
    public GaodeMapCmd getAddressByLocation(GaodeMapCmd cmd) {
        return ConvertorHelper.copyProperties(gaodeMapGateway.getAddressByLocation(ConvertorHelper.copyProperties(cmd, GaodeMapEntity.class)), GaodeMapCmd.class);
    }

    @JProfiler
    @Override
    public GaodeMapCmd getLocationByAddress(GaodeMapCmd cmd) {
        return ConvertorHelper.copyProperties(gaodeMapGateway.getLocationByAddress(ConvertorHelper.copyProperties(cmd, GaodeMapEntity.class)), GaodeMapCmd.class);
    }
}
