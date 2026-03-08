package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.ServiceRoleApi;
import com.xyy.ebike.management.api.clientobject.ServiceRoleCO;
import com.xyy.ebike.management.api.dto.IdsCmd;
import com.xyy.ebike.management.api.dto.ServiceRoleCmd;
import com.xyy.ebike.management.app.ServiceRoleService;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author liu'li'yi
 * @description
 * @date 2023/04/18 14:18
 */
@RestController
public class ServiceRoleController implements ServiceRoleApi {

    @Resource
    private ServiceRoleService serviceRoleService;

    @Override
    public Result<Boolean> batchSave(ServiceRoleCmd cmd) {
        Boolean save = serviceRoleService.batchSave(cmd);
        return ResultHelper.success(save);
    }

    @Override
    public Result<ServiceRoleCO> getServiceIdsByRole(IdsCmd cmd) {
        return ResultHelper.success(serviceRoleService.getServiceIdsByRole(cmd));
    }
}
