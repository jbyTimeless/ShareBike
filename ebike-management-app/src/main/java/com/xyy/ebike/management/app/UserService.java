package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.authorization.EbikeUserDetails;
import com.xyy.ebike.management.api.clientobject.UserCO;
import com.xyy.ebike.management.api.clientobject.UserSourceCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.UserPageQuery;
import com.xyy.ebike.management.api.shortcut.PersonalizeCmd;
import com.xyy.ebike.management.api.shortcut.PersonalizeConfigCo;
import com.xyy.ebike.management.api.shortcut.ShortcutCmd;
import com.xyy.ebike.management.api.shortcut.ShortcutCo;
import com.xyy.ebike.management.domain.entity.LoginEntity;
import com.xyy.ebike.management.domain.entity.UserEntity;

import java.util.List;
import java.util.Set;

/**
 * <p>
 * 用户信息表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
public interface UserService {

    Integer create(UserCmd cmd);

    Integer update(UserCmd cmd);

    Integer batchUpdate(UserBatchUpdateCmd cmd);

    Integer delete(Long id);

    PageDTO<UserCO> getPageList(UserPageQuery query);

    UserCO getUserById(Long id);

    EbikeUserDetails getUserByPhone(String phone, LoginEntity loginEntity);

    UserCO getUserByPhone(String phone);

    UserCO getUserByEmail(String email);

    UserCO getUserByPin(String pin);

    List<UserEntity> getUserListByPin(UserCmd cmd);

    List<UserEntity> getUserByRoleId(IdCmd cmd);

    /**
     * 获取登录用户
     *
     * @param cmd
     * @return
     */
    UserSourceCo getSourceByToken(UserSourceCmd cmd);

    /**
     * 获取用户详情中权限树
     *
     * @param cmd
     * @return
     */
    UserSourceCo getSourceByUserId(UserSourceCmd cmd);

    /**
     * 获取角色详情中的权限树
     *
     * @param cmd
     * @return
     */
    UserSourceCo getSourceByRole(UserSourceCmd cmd);

    List<UserCO> getUserListByMenuPerms(MenuPermsCmd cmd);

    Integer status(IdCmd cmd);

    List<UserCO> getList(ManagementUserListQuery query);

    Set<String> carInfos(BaseCmd cmd);

    List<UserCO> listByServiceIds(IdsCmd cmd);

    void updateLastLogin(UserCmd userCmd);

    void editShortcut(ShortcutCmd shortcutCmd);

    ShortcutCo getMyShortcut(ShortcutCmd cmd);

    PageDTO<UserCO> stationPage(BasePageCmd cmd);

    Boolean isSuperAdmin(IdCmd cmd);

    List<UserCO> getUserByName(UserCmd userCmd);

    void editPersonalizeConfig(PersonalizeCmd cmd);

    PersonalizeConfigCo getPersonalizeConfig(PersonalizeCmd cmd);

    Boolean noPassword(BaseCmd cmd);

    Boolean forgetPassword(UserPwdCmd cmd);

    Boolean updatePassword(UserPwdCmd cmd);

    Boolean resetPassword(UserPwdCmd cmd);

    Boolean setPassword(UserPwdCmd cmd);

    boolean isRoot(String pin);
}
