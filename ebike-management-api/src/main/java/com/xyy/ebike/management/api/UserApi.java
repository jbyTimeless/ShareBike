package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.UserCO;
import com.xyy.ebike.management.api.clientobject.UserSourceCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.UserPageQuery;
import com.xyy.ebike.management.api.shortcut.PersonalizeCmd;
import com.xyy.ebike.management.api.shortcut.PersonalizeConfigCo;
import com.xyy.ebike.management.api.shortcut.ShortcutCmd;
import com.xyy.ebike.management.api.shortcut.ShortcutCo;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Set;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName UserApi.java
 * @Description
 * @createTime 2021年11月02日 10:36:00
 */
@FeignClient(name = "ebike-management", contextId = "user")
public interface UserApi {
    /**
     * 新增
     *
     * @param cmd 入参
     * @return 结果
     */
    @PostMapping("user/add")
    Result<Integer> create(@Validated(CreateGroup.class) @RequestBody UserCmd cmd);

    /**
     * 修改
     *
     * @param cmd 入参
     * @return 结果
     */
    @PostMapping("user/update")
    Result<Integer> update(@Validated(UpdateGroup.class) @RequestBody UserCmd cmd);

    @PostMapping("/user/batchUpdate")
    Result<Integer> batchUpdate(@Validated @RequestBody UserBatchUpdateCmd cmd);

    /**
     * 删除
     *
     * @param cmd 入参
     * @return 结果
     */
    @PostMapping("user/delete")
    Result<Integer> delete(@Validated(DeleteGroup.class) @RequestBody UserCmd cmd);

    /**
     * 分页查询
     *
     * @param query 入参
     * @return 出参
     */
    @PostMapping("user/page")
    Result<PageDTO<UserCO>> page(@RequestBody UserPageQuery query);


    /**
     * 查询所有启用的用户
     *
     * @param query 入参
     * @return 出参
     */
    @PostMapping("user/list")
    Result<List<UserCO>> list(@RequestBody ManagementUserListQuery query);

    /**
     * 查询用户
     *
     * @param cmd 入参
     * @return 结果
     */
    @PostMapping("user/getUserById")
    Result<UserCO> getUserById(@Validated(QueryGroup.class) @RequestBody UserCmd cmd);

    /**
     * 查询用户
     *
     * @param cmd 入参
     * @return 结果
     */
    @PostMapping("user/getUserByPhone")
    Result<UserCO> getUserByPhone(@RequestBody UserCmd cmd);

    /**
     * 查询用户
     *
     * @param cmd 入参
     * @return 结果
     */
    @PostMapping("user/getUserByEmail")
    Result<UserCO> getUserByEmail(@RequestBody UserCmd cmd);

    /**
     * 查询用户
     *
     * @param cmd 入参
     * @return 结果
     */
    @PostMapping("user/getUserByPin")
    Result<UserCO> getUserByPin(@RequestBody UserCmd cmd);

    /**
     * 根据pin数组查询用户
     *
     * @param cmd
     * @return
     */
    @PostMapping("user/getUserListByPin")
    Result<List<UserCO>> getUserListByPin(@RequestBody UserCmd cmd);

    /**
     * 根据角色ID获取用户列表
     *
     * @param cmd
     * @return
     */
    @PostMapping("user/getListByRoleId")
    Result<List<UserCO>> getUserByRoleId(@RequestBody IdCmd cmd);

    @PostMapping("user/getSourceByToken")
    Result<UserSourceCo> getSourceByToken(@RequestBody UserSourceCmd cmd);

    /**
     * 根据权限查询用户
     *
     * @param cmd
     * @return
     */
    @PostMapping("/user/getUserListByMenuPerms")
    Result<List<UserCO>> getUserListByMenuPerms(@RequestBody @Validated MenuPermsCmd cmd);

    @PostMapping("user/status")
    Result<Integer> status(@Validated @RequestBody IdCmd cmd);

    /**
     * 获取用户能够查看到到车辆列表
     * 返回空集合时，表示可以查看全部车辆数
     *
     * @param cmd
     * @return
     */
    @PostMapping("user/carInfos")
    Result<Set<String>> carInfos(@RequestBody BaseCmd cmd);

    /**
     * 根据服务区ID数组，查询用户列表
     *
     * @param cmd
     * @return
     */
    @PostMapping("user/listByServiceIds")
    Result<List<UserCO>> listByServiceIds(@RequestBody @Validated IdsCmd cmd);

    /**
     * 更新用户最经登陆时间
     * @param cmd
     * @return
     */
    @PostMapping("user/updateLastLogin")
    Result<Integer> updateLastLogin(@RequestBody @Validated UserCmd cmd);

    /**
     * 编辑快捷方式
     * @param cmd
     * @return
     */
    @PostMapping("user/editShortcut")
    Result<Integer> editShortcut(@RequestBody @Validated(ShortcutCmd.Add.class) ShortcutCmd cmd);

    /**
     * 获取快捷方式
     * @param cmd
     * @return
     */
    @PostMapping("user/getMyShortcut")
    Result<ShortcutCo> getMyShortcut(@RequestBody @Validated(ShortcutCmd.Get.class) ShortcutCmd cmd);

    /**
     * 修改个性化配置
     * @param cmd
     * @return
     */
    @PostMapping("user/editPersonalizeConfig")
    Result<Integer> editPersonalizeConfig(@RequestBody @Validated(PersonalizeCmd.Add.class) PersonalizeCmd cmd);

    /**
     * 获取个性化配置
     * @param cmd
     * @return
     */
    @PostMapping("user/getPersonalizeConfig")
    Result<PersonalizeConfigCo> getPersonalizeConfig(@RequestBody @Validated(PersonalizeCmd.Get.class) PersonalizeCmd cmd);

    @PostMapping("user/stationPage")
    Result<PageDTO<UserCO>> stationPage(@RequestBody @Validated BasePageCmd cmd);

    @PostMapping("/user/super")
    Result<Boolean> isSuperAdmin(@RequestBody @Validated IdCmd cmd);

    @PostMapping("/user/getUserByName")
    Result<List<UserCO>> getUserByName(@RequestBody @Validated UserCmd userCmd);

    /**
     * 忘记密码
     */
    @PostMapping("user/forget-password")
    Result<Boolean> forgetPassword(@RequestBody @Validated(UserPwdCmd.Forget.class) UserPwdCmd cmd);

    /**
     * 修改密码
     */
    @PostMapping("user/update-password")
    Result<Boolean> updatePassword(@RequestBody @Validated(UserPwdCmd.Update.class) UserPwdCmd cmd);

    /**
     * 修改密码
     */
    @PostMapping("user/isRoot")
    Result<Boolean> isRoot(@RequestBody @Validated UserCmd cmd);

    /**
     * 重置密码
     *
     * @param cmd
     * @return
     */
    @PostMapping("/user/reset-password")
    Result<Boolean> resetPassword(@RequestBody @Validated(UserPwdCmd.Reset.class) UserPwdCmd cmd);

    /**
     * 无密码
     *
     * @param cmd
     * @return
     */
    @PostMapping("user/no-password")
    Result<Boolean> noPassword(@RequestBody @Validated BaseCmd cmd);

    /**
     * 设置密码
     *
     * @param cmd
     * @return
     */
    @PostMapping("user/set-password")
    Result<Boolean> setPassword(@RequestBody @Validated(UserPwdCmd.Set.class) UserPwdCmd cmd);
}
