package com.xyy.ebike.management.controller;


import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.MenuApi;
import com.xyy.ebike.management.api.clientobject.MenuCO;
import com.xyy.ebike.management.api.dto.IdCmd;
import com.xyy.ebike.management.api.dto.MenuCmd;
import com.xyy.ebike.management.api.dto.UserCmd;
import com.xyy.ebike.management.api.query.MenuQuery;
import com.xyy.ebike.management.app.MenuService;


import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 菜单表 前端控制器
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-03
 */
@RestController
public class MenuController implements MenuApi {

    @Autowired
    private MenuService menuService;

    @JProfiler
    @Override
    public Result<Integer> create(MenuCmd cmd) {
        return ResultHelper.success(menuService.create(cmd));
    }

    @JProfiler
    @Override
    public Result<Integer> update(MenuCmd cmd) {
        return ResultHelper.success(menuService.update(cmd));
    }

    @JProfiler
    @Override
    public Result<Integer> delete(MenuCmd cmd) {
        return ResultHelper.success(menuService.delete(cmd.getId()));
    }

    @JProfiler
    @Override
    public Result<List<MenuCO>> getMenuTree(MenuQuery query) {
        return ResultHelper.success(menuService.getMenuTree(query));
    }

    @JProfiler
    @Override
    public Result<List<MenuCO>> getMenuTreeByRoleId(IdCmd cmd) {
        return ResultHelper.success(menuService.getMenuTreeByRoleId(cmd));
    }

    @JProfiler
    @Override
    public Result<List<MenuCO>> list(MenuCmd cmd) {
        return ResultHelper.success(menuService.list(cmd));
    }

    @JProfiler
    @Override
    public Result<List<MenuCO>> all(MenuCmd cmd) {
        return ResultHelper.success(menuService.all(cmd));
    }

    @JProfiler
    @Override
    public Result<List<MenuCO>> getMenuByPin(UserCmd cmd) {
        return ResultHelper.success(menuService.getMenuByPin(cmd));
    }
}
