package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.clientobject.BusinessAssetsCO;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.app.BusinessAssetsService;
import com.xyy.ebike.management.domain.gateway.BusinessAssetsGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author wxd
 * @date 2022-07-22 16:32
 */
@Service
public class BusinessAssetsServiceImpl implements BusinessAssetsService {

    @Resource
    private BusinessAssetsGateway businessAssetsGateway;

    @JProfiler
    @Override
    public BusinessAssetsCO info(BaseCmd cmd) {
        return ConvertorHelper.copyProperties(businessAssetsGateway.info(CommandContextHolder.getTenantId()), BusinessAssetsCO.class);
    }
}
