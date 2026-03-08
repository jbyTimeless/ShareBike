package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.BusinessAssetsApi;
import com.xyy.ebike.management.api.clientobject.BusinessAssetsCO;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.app.BusinessAssetsService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author wxd
 * @date 2022-07-22 16:31
 */
@RestController
public class BusinessAssetsController implements BusinessAssetsApi {

    @Resource
    private BusinessAssetsService businessAssetsService;

    @JProfiler
    @Override
    public Result<BusinessAssetsCO> info(BaseCmd cmd) {
        return ResultHelper.success(businessAssetsService.info(cmd));
    }
}
