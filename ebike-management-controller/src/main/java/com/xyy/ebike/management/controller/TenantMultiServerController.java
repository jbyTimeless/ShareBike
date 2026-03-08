package com.xyy.ebike.management.controller;


import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.TenantMultiServerApi;
import com.xyy.ebike.management.api.clientobject.TenantMultiServerCo;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.TenantMultiServerCmd;
import com.xyy.ebike.management.api.dto.TenantMultiServerQry;
import com.xyy.ebike.management.app.TenantMultiServerService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 租户中台服务绑定关系 前端控制器
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-03-15
 */
@RestController
public class TenantMultiServerController implements TenantMultiServerApi {

    @Resource
    private TenantMultiServerService tenantMultiServerService;

    @JProfiler
    @Override
    public Result<Integer> create(TenantMultiServerCmd cmd) {
        tenantMultiServerService.create(cmd);
        return ResultHelper.success();
    }

    @JProfiler
    @Override
    public Result<List<TenantMultiServerCo>> getAllConfig(BaseCmd cmd) {
        return ResultHelper.success(tenantMultiServerService.getAllConfig());
    }

    @JProfiler
    @Override
    public Result<TenantMultiServerCo> getAllConfigByTenantId(TenantMultiServerQry cmd) {
        return ResultHelper.success(tenantMultiServerService.getAllConfigByTenantId(cmd));
    }
}
