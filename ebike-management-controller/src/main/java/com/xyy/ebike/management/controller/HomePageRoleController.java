package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.HomePageRoleApi;
import com.xyy.ebike.management.api.clientobject.HomePageRoleCO;
import com.xyy.ebike.management.api.dto.HomePageRoleCmd;
import com.xyy.ebike.management.api.dto.IdCmd;
import com.xyy.ebike.management.app.HomePageRoleService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName HomePageRoleController.java
 * @Description 首页视图
 * @createTime 2022年01月13日 17:59:00
 */
@RestController
public class HomePageRoleController implements HomePageRoleApi {
    @Resource
    private HomePageRoleService homePageRoleService;

    /**
     * 提交
     * @param cmd
     * @return
     */
    @JProfiler
    @Override
    public Result<Boolean> addOrUpdate(HomePageRoleCmd cmd) {
        homePageRoleService.addOrUpdate(cmd);
        return ResultHelper.success(true);
    }

    /**
     * 根据roleId查询
     * @param cmd
     * @return
     */
    @JProfiler
    @Override
    public Result<HomePageRoleCO> getByRoleId(IdCmd cmd) {
        return ResultHelper.success(homePageRoleService.getByRoleId(cmd));
    }
}
