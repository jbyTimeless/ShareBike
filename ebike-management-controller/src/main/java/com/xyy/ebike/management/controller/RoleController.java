package com.xyy.ebike.management.controller;


import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.RoleApi;
import com.xyy.ebike.management.api.clientobject.RoleCO;
import com.xyy.ebike.management.api.clientobject.RoleManagementCO;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.RoleBatchUpdateCmd;
import com.xyy.ebike.management.api.dto.RoleCmd;
import com.xyy.ebike.management.api.query.RolePageQuery;
import com.xyy.ebike.management.app.RoleService;


import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 角色表 前端控制器
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
@RestController
public class RoleController implements RoleApi {

    @Resource
    private RoleService roleService;

    
    @Override
    public Result<Boolean> create(RoleCmd cmd) {
        return ResultHelper.success(roleService.create(cmd));
    }

    
    @Override
    public Result<Boolean> update(RoleCmd cmd) {
        return ResultHelper.success(roleService.update(cmd));
    }

    
    @Override
    public Result<Integer> delete(RoleCmd cmd) {
        return ResultHelper.success(roleService.delete(cmd.getId()));
    }

    
    @Override
    public Result<PageDTO<RoleCO>> getPageList(RolePageQuery query) {
        return ResultHelper.success(roleService.getPageList(query));
    }

    
    @Override
    public Result<RoleCO> select(RoleCmd cmd) {
        return ResultHelper.success(roleService.select(cmd.getId()));
    }

    @Override
    public Result<Integer> batchUpdate(RoleBatchUpdateCmd cmd) {
        return ResultHelper.success(roleService.batchUpdate(cmd));
    }

    
    @Override
    public Result<List<RoleCO>> list(RoleCmd cmd) {
        return ResultHelper.success(roleService.list(cmd));
    }

    
    @Override
    public Result<Boolean> disableEnabled(RoleCmd cmd) {
        return ResultHelper.success(roleService.disableEnabled(cmd));
    }

    /**
     * 商家端角色列表
     * @param cmd
     * @return
     */
    
    @Override
    public Result<List<RoleCO>> appList(RoleCmd cmd) {
        return ResultHelper.success(roleService.appList(cmd));
    }

    
    @Override
    public Result<List<RoleManagementCO>> management(RoleCmd cmd) {
        return ResultHelper.success(roleService.management(cmd));
    }

    @Override
    public Result<RoleCO> getRootRole(BaseCmd cmd) {
        return ResultHelper.success(roleService.getRootRole(cmd));
    }
}
