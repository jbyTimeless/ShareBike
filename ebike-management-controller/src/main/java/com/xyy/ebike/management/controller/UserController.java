package com.xyy.ebike.management.controller;


import com.alibaba.fastjson.JSON;
import com.xyy.common.utils.*;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.UserApi;
import com.xyy.ebike.management.api.clientobject.UserCO;
import com.xyy.ebike.management.api.clientobject.UserSourceCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.UserPageQuery;
import com.xyy.ebike.management.api.shortcut.PersonalizeCmd;
import com.xyy.ebike.management.api.shortcut.PersonalizeConfigCo;
import com.xyy.ebike.management.api.shortcut.ShortcutCmd;
import com.xyy.ebike.management.api.shortcut.ShortcutCo;
import com.xyy.ebike.management.app.UserService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.utils.StringUtils;


import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Set;

/**
 * <p>
 * 用户信息表 前端控制器
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
@RestController
@Slf4j
public class UserController implements UserApi {

    @Resource
    private UserService userService;

    @JProfiler
    @Override
    public Result<Integer> create(UserCmd cmd) {
        Assert.isTrue(ValidUtils.validPhone(cmd.getPhone()), ManagementMsgCode.LOGIN_PHONE_ERROR);
        if (cmd.getStatus() == null) {
            cmd.setStatus(Boolean.TRUE);
        }
        return ResultHelper.success(userService.create(cmd));
    }

    @JProfiler
    @Override
    public Result<Integer> update(UserCmd cmd) {
        Assert.isTrue(ValidUtils.validPhone(cmd.getPhone()), ManagementMsgCode.LOGIN_PHONE_ERROR);
        return ResultHelper.success(userService.update(cmd));
    }

    @JProfiler
    @Override
    public Result<Integer> batchUpdate(UserBatchUpdateCmd cmd) {
        return ResultHelper.success(userService.batchUpdate(cmd));
    }

    @JProfiler
    @Override
    public Result<Integer> delete(UserCmd cmd) {
        return ResultHelper.success(userService.delete(cmd.getId()));
    }

    @JProfiler
    @Override
    public Result<PageDTO<UserCO>> page(UserPageQuery query) {
        return ResultHelper.success(userService.getPageList(query));
    }

    @Override
    public Result<List<UserCO>> list(ManagementUserListQuery query) {
        log.info("query list value is {}", JSON.toJSONString(query.getStatus()));
        return ResultHelper.success(userService.getList(query));
    }

    @JProfiler
    @Override
    public Result<UserCO> getUserById(UserCmd cmd) {
        return ResultHelper.success(userService.getUserById(cmd.getId()));
    }

    @JProfiler
    @Override
    public Result<UserCO> getUserByPhone(UserCmd cmd) {
        return ResultHelper.success(ConvertorHelper.copyProperties(userService.getUserByPhone(cmd.getPhone()), UserCO.class));
    }

    @JProfiler
    @Override
    public Result<UserCO> getUserByEmail(UserCmd cmd) {
        return ResultHelper.success(ConvertorHelper.copyProperties(userService.getUserByEmail(cmd.getEmail()), UserCO.class));
    }

    @JProfiler
    @Override
    public Result<UserCO> getUserByPin(UserCmd cmd) {
        return ResultHelper.success(ConvertorHelper.copyProperties(
                userService.getUserByPin(StringUtils.isNotEmpty(cmd.getPin()) ? cmd.getPin() : CommandContextHolder.getCommandContext().getPin()), UserCO.class));
    }

    @JProfiler
    @Override
    public Result<List<UserCO>> getUserListByPin(UserCmd cmd) {
        Assert.notEmpty(cmd.getPins(), ManagementMsgCode.PARAM_MISS);
        return ResultHelper.success(ConvertorHelper.convert(userService.getUserListByPin(cmd), UserCO.class));
    }

    @JProfiler
    @Override
    public Result<List<UserCO>> getUserByRoleId(IdCmd cmd) {
        return ResultHelper.success(ConvertorHelper.convert(userService.getUserByRoleId(cmd), UserCO.class));
    }

    @JProfiler
    @Override
    public Result<UserSourceCo> getSourceByToken(UserSourceCmd cmd) {
        return ResultHelper.success((userService.getSourceByToken(cmd)));
    }

    /**
     * 根据权限查询用户
     * @param cmd
     * @return
     */
    @JProfiler
    @Override
    public Result<List<UserCO>> getUserListByMenuPerms(MenuPermsCmd cmd) {
        return ResultHelper.success(userService.getUserListByMenuPerms(cmd));
    }

    @JProfiler
    @Override
    public Result<Integer> status(IdCmd cmd) {
        return ResultHelper.success(userService.status(cmd));
    }

    @JProfiler
    @Override
    public Result<Set<String>> carInfos(BaseCmd cmd) {
        return ResultHelper.success(userService.carInfos(cmd));
    }

    @JProfiler
    @Override
    public Result<List<UserCO>> listByServiceIds(IdsCmd cmd) {
        return ResultHelper.success(userService.listByServiceIds(cmd));
    }

    @Override
    public Result<Integer> updateLastLogin(UserCmd cmd) {
        userService.updateLastLogin(cmd);
        return ResultHelper.success(1);
    }

    @Override
    public Result<Integer> editShortcut(ShortcutCmd cmd) {
        userService.editShortcut(cmd);
        return ResultHelper.success(1);
    }

    @Override
    public Result<ShortcutCo> getMyShortcut(ShortcutCmd cmd) {
        return ResultHelper.success(userService.getMyShortcut(cmd));
    }

    @Override
    public Result<Integer> editPersonalizeConfig(PersonalizeCmd cmd) {
        userService.editPersonalizeConfig(cmd);
        return ResultHelper.success(1);
    }

    @Override
    public Result<PersonalizeConfigCo> getPersonalizeConfig(PersonalizeCmd cmd) {
        return ResultHelper.success(userService.getPersonalizeConfig(cmd));
    }

    @Override
    public Result<PageDTO<UserCO>> stationPage(BasePageCmd cmd) {
        return ResultHelper.success(userService.stationPage(cmd));
    }

    @Override
    public Result<Boolean> isSuperAdmin(IdCmd cmd) {
        return ResultHelper.success(userService.isSuperAdmin(cmd));
    }

    @Override
    public Result<Boolean> forgetPassword(UserPwdCmd cmd) {
        return ResultHelper.success(userService.forgetPassword(cmd));
    }

    @Override
    public Result<Boolean> updatePassword(UserPwdCmd cmd) {
        return ResultHelper.success(userService.updatePassword(cmd));
    }

    @Override
    public Result<Boolean> isRoot(UserCmd cmd) {
        return ResultHelper.success(userService.isRoot(
                StringUtils.isNotEmpty(cmd.getPin()) ? cmd.getPin() : CommandContextHolder.getCommandContext().getPin()));

    }
    @Override
    public Result<Boolean> resetPassword(UserPwdCmd cmd) {
        return ResultHelper.success(userService.resetPassword(cmd));
    }

    @Override
    public Result<Boolean> noPassword(BaseCmd cmd) {
        return ResultHelper.success(userService.noPassword(cmd));
    }

    @Override
    public Result<Boolean> setPassword(UserPwdCmd cmd) {
        return ResultHelper.success(userService.setPassword(cmd));
    }

    @Override
    public Result<List<UserCO>> getUserByName(UserCmd userCmd) {
        return ResultHelper.success(userService.getUserByName(userCmd));
    }
}
