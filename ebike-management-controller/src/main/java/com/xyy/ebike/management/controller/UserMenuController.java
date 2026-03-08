package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.UserMenuApi;
import com.xyy.ebike.management.api.dto.UserMenuCmd;
import com.xyy.ebike.management.app.UserMenuService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 便捷菜单
 *
 * @author wxd
 * @date 2022-02-21 10:14
 */
@RestController
public class UserMenuController implements UserMenuApi {

    @Resource
    private UserMenuService userMenuService;

    @Override
    @JProfiler
    public Result<Boolean> save(UserMenuCmd cmd) {
        return ResultHelper.success(userMenuService.save(cmd));
    }

}
