package com.xyy.ebike.management.app.impl;

import com.alibaba.fastjson.JSONObject;
import com.xyy.common.constant.MsgCodeEnum;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.authorization.EbikeUserDetails;
import com.xyy.ebike.management.api.clientobject.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.UserPageQuery;
import com.xyy.ebike.management.api.shortcut.PersonalizeCmd;
import com.xyy.ebike.management.api.shortcut.PersonalizeConfigCo;
import com.xyy.ebike.management.api.shortcut.ShortcutCmd;
import com.xyy.ebike.management.api.shortcut.ShortcutCo;
import com.xyy.ebike.management.app.*;
import com.xyy.ebike.management.common.config.ApplicationProperties;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.enums.OperatorTypeEnum;
import com.xyy.ebike.management.common.utils.RandomPwdUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.common.utils.ip.AddressUtils;
import com.xyy.ebike.management.common.utils.ip.IpUtils;
import com.xyy.ebike.management.common.utils.servlet.ServletUtils;
import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.gateway.*;
import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.gateway.*;
import com.xyy.ebike.management.domain.query.UserDomainPageQuery;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.ebike.management.api.clientobject.*;
import com.xyy.ebike.management.app.*;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 用户信息表 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserGateway userGateway;

    @Resource
    private PermissionGateway permissionDataApi;

    @Resource
    private UserDeviceRecordGateway userDeviceRecordGateway;

    @Resource
    private UserDeviceGateway userDeviceGateway;

    @Resource
    private MoveCarGateway moveCarGateway;

    @Resource
    private ChangeBatteryGateway changeBatteryGateway;

    @Resource
    private MenuGateway menuGateway;

    @Resource
    private ServiceRoleGateway serviceRoleGateway;

    @Resource
    private MenuService menuService;

    @Resource
    private RoleGateway roleGateway;
    @Resource
    private MenuRoleGateway menuRoleGateway;
    @Resource
    private HomePageRoleGateway homePageRoleGateway;
    @Resource
    private UserMenuGateway userMenuGateway;
    @Resource
    private CarInfoRoleGateway carInfoRoleGateway;
    @Resource
    private UserShortcutGateway userShortcutGateway;

    @Autowired
    private ApplicationProperties applicationProperties;

    @Resource
    private CodeService codeService;

    @Resource
    private SmsService smsService;

    @Resource
    private MsgTemplateService msgTemplateService;

    @Resource
    private LoginDeviceGateway loginDeviceGateway;

    @JProfiler
    @Override
    public Integer create(UserCmd cmd) {
        userGateway.create(ConvertorHelper.copyProperties(cmd, UserEntity.class));
        return 1;
    }

    @JProfiler
    @Override
    public Integer update(UserCmd cmd) {
        return userGateway.update(ConvertorHelper.copyProperties(cmd, UserEntity.class));
    }

    @Override
    public Integer batchUpdate(UserBatchUpdateCmd cmd) {
        return userGateway.batchUpdate(cmd.getPins(), cmd.getType());
    }

    @JProfiler
    @Override
    public Integer delete(Long id) {
        return userGateway.delete(id);
    }

    @JProfiler
    @Override
    public PageDTO<UserCO> getPageList(UserPageQuery query) {
        return ConvertorHelper.convert(userGateway.getPageList(ConvertorHelper.copyProperties(query, UserDomainPageQuery.class)), UserCO.class);
    }

    @JProfiler
    @Override
    public UserCO getUserById(Long id) {
        UserEntity userEntity = userGateway.getUserById(id);
        UserCO userCO = ConvertorHelper.copyProperties(userEntity, UserCO.class);
        userCO.setIzRoot(userGateway.isRoot(userEntity));
        return userCO;
    }


    @JProfiler
    @Override
    public EbikeUserDetails getUserByPhone(String phone, LoginEntity loginEntity) {
        if (StringUtils.isEmpty(phone)) {
            throw new BizException(ManagementMsgCode.USERNAME_NOT_FOUND);
        }
        EbikeUserDetails userDetails = new EbikeUserDetails();
        UserEntity userDO = userGateway.getUserByPhone(phone);
        if (StringUtils.isNull(userDO)) {
            throw new BizException(ManagementMsgCode.USER_NOT_FOUND);
        }
        if (userDO.getIzDevice()) {
            if (OperatorTypeEnum.MOBILE.getCode().equals(loginEntity.getType())) {
                // 手机用户
                // 验证是否授权
                UserDeviceEntity userDeviceEntity = ConvertorHelper.copyProperties(loginEntity, UserDeviceEntity.class).setUserId(userDO.getId());
                if (!userDeviceGateway.select(userDeviceEntity)) {
                    throw new BizException(ManagementMsgCode.LOGIN_DEVICE_NOT_AUTH);
                }
            } else if (OperatorTypeEnum.MANAGE.getCode().equals(loginEntity.getType())) {
                // 后台用户 获取后台用户的地址是否与上次一直
                UserDeviceRecordEntity userDeviceRecordEntity = ConvertorHelper.copyProperties(loginEntity, UserDeviceRecordEntity.class).setUserId(userDO.getId());
                UserDeviceRecordEntity record = userDeviceRecordGateway.select(userDeviceRecordEntity);
                if (StringUtils.isNotNull(record) && !record.getLoginAddress().equals(AddressUtils.getRealAddressByIP(IpUtils.getIpAddr(ServletUtils.getRequest())))) {
                    throw new BizException(ManagementMsgCode.LOGIN_DEVICE_NOT_AUTH);
                }
            }
        }
        // 登录成功
        userDetails.setUsername(userDO.getPin());
        // 获取用户权限
        userDetails.setAuthorities(permissionDataApi.getRolePermission(userDO.getId()));
        return userDetails;
    }

    @JProfiler
    @Override
    public UserCO getUserByPhone(String phone) {
        if (StringUtils.isEmpty(phone)) {
            throw new BizException(ManagementMsgCode.USERNAME_NOT_FOUND);
        }
        UserEntity userDO = userGateway.getUserByPhone(phone);
        if (StringUtils.isNull(userDO)) {
            throw new BizException(ManagementMsgCode.USER_NOT_FOUND);
        }
        // 登录成功
        UserCO userCO = ConvertorHelper.copyProperties(userDO, UserCO.class);

        Set<String> roles = permissionDataApi.getRolePermission(userDO.getId());

        // 获取用户角色
        userCO.setAuthorities(roles);

        userCO.setIzRoot(userGateway.isRoot(userDO));
        // 获取用户菜单code和视图权限
        getUserPermission(userCO, roles);
        return userCO;
    }

    @JProfiler
    @Override
    public UserCO getUserByEmail(String email) {
        if (StringUtils.isEmpty(email)) {
            throw new BizException(ManagementMsgCode.USERNAME_NOT_FOUND);
        }
        UserEntity userDO = userGateway.getUserByEmail(email);
        if (StringUtils.isNull(userDO)) {
            throw new BizException(ManagementMsgCode.USER_NOT_FOUND);
        }
        // 登录成功
        UserCO userCO = ConvertorHelper.copyProperties(userDO, UserCO.class);
        // 获取用户权限
        Set<String> roles = permissionDataApi.getRolePermission(userDO.getId());

        // 获取用户角色
        userCO.setAuthorities(roles);

        userCO.setIzRoot(userGateway.isRoot(userDO));
        // 获取用户菜单code和视图权限
        getUserPermission(userCO, roles);
        return userCO;
    }

    @JProfiler
    @Override
    public UserCO getUserByPin(String pin) {
        if (StringUtils.isEmpty(pin)) {
            throw new BizException(ManagementMsgCode.USERNAME_NOT_FOUND);
        }
        UserEntity userDO = userGateway.getUserByPin(pin);
        if (StringUtils.isNull(userDO)) {
            throw new BizException(ManagementMsgCode.USER_NOT_FOUND);
        }
        // 登录成功
        UserCO userCO = ConvertorHelper.copyProperties(userDO, UserCO.class);
        String tenantId = CommandContextHolder.getTenantId();
        userCO.setDisplayCarPercent(this.applicationProperties.getDisplayCarPercent(tenantId));
        Set<String> roles = permissionDataApi.getRolePermission(userDO.getId());
        // 获取用户权限
        userCO.setAuthorities(roles);
        userCO.setIzRoot(userGateway.isRoot(userDO));
        // 是否设置密码
        userCO.setHasPassword(StringUtils.isNotEmpty(userDO.getPassword()));
        // 获取用户菜单code和视图权限
        getUserPermission(userCO, roles);
        return userCO;
    }

    /**
     * 获取用户权限
     *
     * @param userCO
     * @param roles
     */
    private void getUserPermission(UserCO userCO, Set<String> roles) {
        if (CollectionUtils.isNotEmpty(roles)) {
            Long roleId = Long.valueOf(roles.iterator().next());
            // 获取角色信息
            RoleEntity roleEntity = roleGateway.select(roleId);
            userCO.setRoleName(roleEntity.getName());
            userCO.setCodes(permissionDataApi.getMenuPermission(userCO.getId()));
            userCO.setSaasCode(menuGateway.getMenuTreeByRoleId(roleId).stream().filter(menu -> "1".equals(menu.getType()))
                    .map(MenuEntity::getPerms).collect(Collectors.toSet()));
            userCO.setChangeBatteryConfigCo(ConvertorHelper.copyProperties(changeBatteryGateway.get(roleId), ChangeBatteryConfigCo.class));
            userCO.setMoveCarConfigCo(ConvertorHelper.copyProperties(moveCarGateway.get(roleId), MoveCarConfigCo.class));
            HomePageRoleEntity entity = homePageRoleGateway.getByRoleId(roleId);
            if (entity != null) {
                userCO.setTabCodes(entity.getTabCodeList());
            } else {
                userCO.setTabCodes(new ArrayList<>());
            }
        } else {
            userCO.setStatus(false);
        }

        // 获取用户常用菜单
        List<UserMenuEntity> userNavMenu = userMenuGateway.userNav(userCO.getId());
        if (StringUtils.isEmpty(userNavMenu)) {
            userCO.setToolNavCodes(new ArrayList<>());
            userCO.setSaasNavCodes(new ArrayList<>());
        } else {
            userCO.setSaasNavCodes(userNavMenu.stream().filter(navMenu -> 1 == navMenu.getType()).map(UserMenuEntity::getPerms).collect(Collectors.toList()));
            userCO.setToolNavCodes(userNavMenu.stream().filter(navMenu -> 2 == navMenu.getType()).map(UserMenuEntity::getPerms).collect(Collectors.toList()));
        }
    }

    @JProfiler
    @Override
    public List<UserEntity> getUserListByPin(UserCmd cmd) {
        return userGateway.getUserListByPin(cmd.getPins());
    }

    @JProfiler
    @Override
    public List<UserEntity> getUserByRoleId(IdCmd cmd) {
        return userGateway.getUserByRoleId(cmd.getId());
    }

    @JProfiler
    @Override
    public UserSourceCo getSourceByToken(UserSourceCmd cmd) {
        UserSourceCo source = new UserSourceCo();
        List<MenuCO> saas = new ArrayList<>();
        List<MenuCO> tool = new ArrayList<>();
        Long[] saasIds = null;
        Long[] toolIds = null;
        Long[] serviceIds = null;
        Long[] serviceList = null;
        UserEntity user = userGateway.getUserByPin(CommandContextHolder.getPin());
        if (StringUtils.isNull(user)) {
            throw new BizException(ManagementMsgCode.USER_NOT_FOUND);
        }
        if (StringUtils.isNotNull(cmd.getUserId())) {
            // 查看用户详情
            return getSourceByUserId(cmd);
        }
        if (StringUtils.isNotNull(cmd.getRoleId())) {
            // 修改/查看角色详情
            return getSourceByRole(cmd);
        }
        // 查询自己的，不需要返回树，新增角色 需要返回树结构
        // 获取登录用户权限
        Long[] roleIds = userGateway.getRoleIds(CommandContextHolder.getPin());
        List<MenuEntity> menus = menuGateway.getMenuTreeByRoleIds(roleIds);
        if (menus != null) {
            List<MenuCO> menuList = ConvertorHelper.convert(menus, MenuCO.class);
            saas = menuList.stream().filter(item -> "1".equals(item.getType())).collect(Collectors.toList());
            saasIds = saas.stream().map(MenuCO::getId).toArray(Long[]::new);
            saas = menuService.getMenu(saas);
            tool = menuList.stream().filter(item -> "2".equals(item.getType())).collect(Collectors.toList());
            toolIds = tool.stream().map(MenuCO::getId).toArray(Long[]::new);
            tool = menuService.getMenu(tool);
        }
        serviceIds = serviceRoleGateway.getServiceIdsByRole(roleIds);
        source.setSaasMenuList(saas);
        source.setToolMenuList(tool);
        source.setServiceList(serviceList);
        source.setSaasMenuIds(saasIds);
        source.setToolMenuIds(toolIds);
        source.setServiceIds(serviceIds);
        return source;
    }

    @Override
    @JProfiler
    public UserSourceCo getSourceByUserId(UserSourceCmd cmd) {
        // 获取用户详情中树结构
        UserEntity user = userGateway.getUserById(cmd.getUserId());
        if (StringUtils.isNull(user)) {
            throw new BizException(ManagementMsgCode.USER_NOT_FOUND);
        }
        // 获取登录用户详情
        UserSourceCo result = new UserSourceCo();
        List<MenuCO> saas = new ArrayList<>();
        List<MenuCO> tool = new ArrayList<>();
        Long[] saasIds = null;
        Long[] toolIds = null;
        Long[] serviceIds;
        Long[] serviceList = null;
        // 对用户权限做重置
        Long[] roleIds = permissionDataApi.getRoleIds(cmd.getUserId());
        List<MenuCO> menuList = null;
        // 登陆人是普通用户
        menuList = ConvertorHelper.convert(menuGateway.getMenuTreeByRoleIds(roleIds), MenuCO.class);
        List<MenuCO> menuIdList = ConvertorHelper.convert(menuGateway.getMenuTreeByRoleIds(roleIds), MenuCO.class);
        if (menuList != null) {
            saas = menuList.stream().filter(item -> "1".equals(item.getType())).collect(Collectors.toList());
            tool = menuList.stream().filter(item -> "2".equals(item.getType())).collect(Collectors.toList());
            saasIds = menuIdList.stream().filter(item -> "1".equals(item.getType())).map(MenuCO::getId).toArray(Long[]::new);
            toolIds = menuIdList.stream().filter(item -> "2".equals(item.getType())).map(MenuCO::getId).toArray(Long[]::new);
            if (!StringUtils.isEmpty(saas)) {
                saas = menuService.getMenu(saas);
            }
            if (!StringUtils.isEmpty(tool)) {
                tool = menuService.getMenu(tool);
            }
        }
        // 对用户服务区ids做重置
        serviceIds = serviceRoleGateway.getServiceIdsByRole(roleIds);
        result.setSaasMenuList(saas);
        result.setToolMenuList(tool);
        result.setServiceList(serviceList);
        result.setSaasMenuIds(saasIds);
        result.setToolMenuIds(toolIds);
        result.setServiceIds(serviceIds);
        return result;
    }

    @Override
    public UserSourceCo getSourceByRole(UserSourceCmd cmd) {
        // 获取角色详情中树结构
        UserSourceCo result = new UserSourceCo();
        List<MenuCO> saas = new ArrayList<>();
        List<MenuCO> tool = new ArrayList<>();
        Long[] saasIds = null;
        Long[] toolIds = null;
        Long[] serviceIds = serviceRoleGateway.getServiceIdsByRole(new Long[]{cmd.getRoleId()});
        Long[] serviceList = null;

        List<Long> roleList = new ArrayList<>();
        roleList.add(cmd.getRoleId());
        roleList.addAll(Arrays.asList(userGateway.getRoleIds(CommandContextHolder.getPin())));
        Long[] roleIds = roleList.toArray(Long[]::new);
        List<MenuCO> menuList = ConvertorHelper.convert(menuGateway.getMenuTreeByRoleIds(roleIds), MenuCO.class);
        if (menuList != null) {
            saas = menuList.stream().filter(item -> "1".equals(item.getType())).collect(Collectors.toList());
            tool = menuList.stream().filter(item -> "2".equals(item.getType())).collect(Collectors.toList());
            if (!StringUtils.isEmpty(saas)) {
                saas = menuService.getMenu(saas);
            }
            if (!StringUtils.isEmpty(tool)) {
                tool = menuService.getMenu(tool);
            }
        }
        List<MenuEntity> menus = menuGateway.getMenuTreeByRoleId(cmd.getRoleId());
        if (menus != null) {
            saasIds = menus.stream().filter(menu -> "1".equals(menu.getType())).map(MenuEntity::getId).toArray(Long[]::new);
            toolIds = menus.stream().filter(menu -> "2".equals(menu.getType())).map(MenuEntity::getId).toArray(Long[]::new);
        }
        result.setSaasMenuList(saas);
        result.setToolMenuList(tool);
        result.setServiceList(serviceList);
        result.setSaasMenuIds(saasIds);
        result.setToolMenuIds(toolIds);
        result.setServiceIds(serviceIds);
        return result;
    }

    @Override
    public List<UserCO> getUserListByMenuPerms(MenuPermsCmd cmd) {
        List<MenuEntity> menuEntityList = menuGateway.getListByPerms(cmd.getPerms());
        if (CollectionUtils.isEmpty(menuEntityList)) {
            return new ArrayList<>();
        }
        List<Long> menuIds = menuEntityList.stream().map(MenuEntity::getId).collect(Collectors.toList());
        List<MenuRoleEntity> menuRoleEntityList = menuRoleGateway.listByMenuIds(menuIds);
        if (CollectionUtils.isEmpty(menuRoleEntityList)) {
            return new ArrayList<>();
        }
        List<Long> roleIds = menuRoleEntityList.stream().map(MenuRoleEntity::getRoleId).collect(Collectors.toList());
        //
        List<Long> userIds = userGateway.listByRoleIds(roleIds).stream().map(UserEntity::getId).collect(Collectors.toList());
        if (userIds.isEmpty()) {
            // 登陆用户没权限
            return null;
        }
        // 所有用户
        List<UserEntity> userList = userGateway.list(new UserEntity());
        // 取交集
        List<UserEntity> filterUser = userList.stream().filter(user -> userIds.contains(user.getId())).collect(Collectors.toList());
        return ConvertorHelper.convert(filterUser, UserCO.class);
    }

    @Override
    public Integer status(IdCmd cmd) {
        return userGateway.status(cmd.getId());
    }

    @Override
    public List<UserCO> getList(ManagementUserListQuery query) {
        return ConvertorHelper.convert(userGateway.getUserList(ConvertorHelper.copyProperties(query, UserEntity.class)), UserCO.class);
    }

    @Override
    public Set<String> carInfos(BaseCmd cmd) {
        UserCO user = getUserByPin(CommandContextHolder.getPin());
        if (user.getAuthorities().isEmpty()) {
            return new HashSet<>();
        }
        return carInfoRoleGateway.list(user.getAuthorities());
    }

    @Override
    public List<UserCO> listByServiceIds(IdsCmd cmd) {
        return ConvertorHelper.convert(userGateway.listByServiceIds(cmd.getIds()), UserCO.class);
    }

    @Override
    public void updateLastLogin(UserCmd userCmd) {
        userGateway.updateLastLogin(userCmd.getPin());
    }

    @Override
    public void editShortcut(ShortcutCmd shortcutCmd) {
        UserEntity userEntity = userGateway.getUserByPin(CommandContextHolder.getPin());
        userShortcutGateway.addOrUpdate(shortcutCmd.getServiceId(), userEntity.getId(), shortcutCmd.getCodes(), 0);
    }

    @Override
    public ShortcutCo getMyShortcut(ShortcutCmd cmd) {
        UserEntity userEntity = userGateway.getUserByPin(CommandContextHolder.getPin());
        return ConvertorHelper.copyProperties(userShortcutGateway.getOne(cmd.getServiceId(), userEntity.getId(), 0), ShortcutCo.class);
    }

    @Override
    public PageDTO<UserCO> stationPage(BasePageCmd cmd) {
        return ConvertorHelper.convert(userGateway.stationPage(cmd.getPageNum(), cmd.getPageSize()), UserCO.class);
    }

    @Override
    public Boolean isSuperAdmin(IdCmd cmd) {
        UserEntity userEntity = userGateway.getUserById(cmd.getId());
        String phone = userEntity.getPhone();
        return userGateway.isSuperAdmin(phone);
    }

    @Override
    public Boolean noPassword(BaseCmd cmd) {
        return userGateway.noPassword(CommandContextHolder.getPin());
    }

    @Override
    public Boolean forgetPassword(UserPwdCmd cmd) {
        boolean verifyMessageCode = codeService.verifyMessageCode(new CodeVerifyCmd().setPhone(cmd.getPhone()).setCode(cmd.getValidCode()).setScene("4"));
        if (!verifyMessageCode) {
            throw new BizException(MsgCodeEnum.EXCEPTION, "验证码错误");
        }
        return userGateway.updatePassword(ConvertorHelper.copyProperties(cmd, UserPwdEntity.class));
    }

    @Override
    public Boolean updatePassword(UserPwdCmd cmd) {
        // 旧密码验证
        UserEntity entity = userGateway.detail(CommandContextHolder.getPin());
        if (!org.apache.commons.lang3.StringUtils.equals(entity.getPassword(), userGateway.secretPwd(cmd.getOldPwd()))) {
            throw new BizException(MsgCodeEnum.EXCEPTION, "密码错误");
        }
        // 旧密码校验通过
        UserPwdEntity userPwdEntity = ConvertorHelper.copyProperties(cmd, UserPwdEntity.class);
        userPwdEntity.setPin(CommandContextHolder.getPin());
        return userGateway.updatePassword(userPwdEntity);
    }

    @Override
    public Boolean resetPassword(UserPwdCmd cmd) {
        // 生成密码
        String newPwd = RandomPwdUtils.randomPassword(9);
        cmd.setNewPwd(newPwd);
        userGateway.updatePassword(ConvertorHelper.copyProperties(cmd, UserPwdEntity.class));
        // 踢下线
        UserEntity user = userGateway.getUserByPhone(cmd.getPhone());
        if (user != null) {
            loginDeviceGateway.clean(user.getPin());
        }
        // 发短信通知
        SmsSendCmd smsSendCmd = new SmsSendCmd();
        smsSendCmd.setCommandContext(CommandContextHolder.getCommandContext());
        smsSendCmd.setPhone(cmd.getPhone());
        try {
            smsSendCmd.setId(msgTemplateService.getDetail(23, 2).getId());
        } catch (Exception e) {
            throw new BizException(ManagementMsgCode.SMS_CODE_TEMPLATE_NOT_EXIST);
        }
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("phone", cmd.getPhone());
        jsonObject.put("password", newPwd);
        smsSendCmd.setTemplateParams(jsonObject);
        smsService.send(smsSendCmd);
        return true;
    }

    @Override
    public Boolean setPassword(UserPwdCmd cmd) {
        UserPwdEntity entity = ConvertorHelper.copyProperties(cmd, UserPwdEntity.class);
        entity.setPin(CommandContextHolder.getPin());
        return userGateway.updatePassword(entity);
    }

    @Override
    public boolean isRoot(String pin) {
        return userGateway.isRoot(pin);
    }

    @Override
    public List<UserCO> getUserByName(UserCmd userCmd) {
        List<UserEntity> byName = userGateway.getByName(userCmd.getName());
        return ConvertorHelper.convert(byName, UserCO.class);
    }

    @Override
    public void editPersonalizeConfig(PersonalizeCmd cmd) {
        UserEntity userEntity = userGateway.getUserByPin(CommandContextHolder.getPin());
        userShortcutGateway.addOrUpdate(cmd.getServiceId(), userEntity.getId(), cmd.getCodes(), cmd.getType());
    }

    @Override
    public PersonalizeConfigCo getPersonalizeConfig(PersonalizeCmd cmd) {
        UserEntity userEntity = userGateway.getUserByPin(CommandContextHolder.getPin());
        return ConvertorHelper.copyProperties(userShortcutGateway.getOnePersonalizeConfig(cmd.getServiceId(), userEntity.getId(), cmd.getType()), PersonalizeConfigCo.class);
    }
}
