package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.PermissionApi;
import com.xyy.ebike.management.api.clientobject.InterfacePermissionCo;
import com.xyy.ebike.management.api.clientobject.PermissionCo;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.PermissionCmd;
import com.xyy.ebike.management.app.PermissionService;

import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author wxd
 * @date 2021-11-22 15:27
 */
@RestController
public class PermissionController implements PermissionApi {

    @Resource
    private PermissionService permissionService;

    @JProfiler
    @Override
    public Result<PermissionCo> detail(PermissionCmd cmd) {
        return ResultHelper.success(permissionService.detail(cmd));
    }

    @Override
    public Result<List<Long>> getServiceRoleByPin(BaseCmd baseCmd) {
        return ResultHelper.success(permissionService.getServiceRoleByPin(baseCmd));
    }

    @JProfiler
    @Override
    public Result<List<InterfacePermissionCo>> list(PermissionCmd cmd) {
        return ResultHelper.success(permissionService.list(cmd));
    }
}
