package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.MenuRoleApi;
import com.xyy.ebike.management.api.clientobject.MenuRoleCO;
import com.xyy.ebike.management.api.clientobject.MenuRoleCmd;
import com.xyy.ebike.management.app.MenuRoleService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author wxd
 * @date 2021-12-21 09:39
 */
@RestController
public class MenuRoleController implements MenuRoleApi {

    @Resource
    private MenuRoleService menuRoleService;

    @JProfiler
    @Override
    public Result<List<MenuRoleCO>> list(MenuRoleCmd cmd) {
        return ResultHelper.success(menuRoleService.list(cmd));
    }
}
