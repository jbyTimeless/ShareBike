package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.clientobject.MenuCO;
import com.xyy.ebike.management.api.dto.IdCmd;
import com.xyy.ebike.management.api.dto.MenuCmd;
import com.xyy.ebike.management.api.dto.UserCmd;
import com.xyy.ebike.management.api.query.MenuQuery;
import com.xyy.ebike.management.app.MenuService;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.MenuEntity;
import com.xyy.ebike.management.domain.gateway.MenuGateway;
import com.xyy.ebike.management.domain.gateway.UserGateway;
import com.xyy.ebike.management.domain.query.MenuDomainQuery;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 菜单表 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-03
 */
@Service
public class MenuServiceImpl implements MenuService {

    @Autowired
    private MenuGateway menuGateway;

    @Resource
    private UserGateway userGateway;

    @JProfiler
    @Override
    public Integer create(MenuCmd cmd) {
        return menuGateway.create(ConvertorHelper.copyProperties(cmd, MenuEntity.class));
    }

    @JProfiler
    @Override
    public Integer update(MenuCmd cmd) {
        return menuGateway.update(ConvertorHelper.copyProperties(cmd, MenuEntity.class));
    }

    @JProfiler
    @Override
    public Integer delete(Long id) {
        return menuGateway.delete(id);
    }

    @JProfiler
    @Override
    public List<MenuCO> getMenuTree(MenuQuery query) {
        List<MenuEntity> entityList = menuGateway.getAllMenu(ConvertorHelper.copyProperties(query, MenuDomainQuery.class));
        List<MenuCO> allMenu = ConvertorHelper.convert(entityList, MenuCO.class);
        // 获取根目录 父id为0的为根目录
        return getMenu(allMenu);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.MENU_LIST_BY_ROLEID)
    public List<MenuCO> getMenuTreeByRoleId(IdCmd cmd) {
        List<MenuCO> list = ConvertorHelper.convert(menuGateway.getMenuTreeByRoleId(cmd.getId()), MenuCO.class);
        return getMenu(list);
    }

    @JProfiler
    @Override
    public List<MenuCO> list(MenuCmd cmd) {
        return ConvertorHelper.convert(menuGateway.list(ConvertorHelper.copyProperties(cmd, MenuEntity.class)), MenuCO.class);
    }

    @JProfiler
    @Override
    public List<MenuCO> getMenu(List<MenuCO> allMenu) {
        List<MenuCO> rootMenu = allMenu.stream().filter(item -> item.getParentId().equals(0L))
                .sorted(Comparator.comparing(MenuCO::getSort)).collect(Collectors.toList());
        rootMenu.forEach(item -> {
            item.setChildren(getChild(item.getId(), allMenu));
        });
        return rootMenu;
    }

    @Override
    public List<MenuCO> all(MenuCmd cmd) {
        List<MenuEntity> menuList = menuGateway.getAllMenu(ConvertorHelper.copyProperties(cmd, MenuDomainQuery.class));
        return ConvertorHelper.convert(menuList, MenuCO.class);
    }

    @Override
    public List<MenuCO> getMenuByPin(UserCmd cmd) {
        Long[] roleIds = userGateway.getRoleIds(StringUtils.isNotEmpty(cmd.getPin()) ? cmd.getPin() : CommandContextHolder.getPin());
        List<MenuEntity> list = menuGateway.getMenuTreeByRoleIds(roleIds);
        return ConvertorHelper.convert(list, MenuCO.class);
    }

    // 获取当前菜单的下一级菜单
    private List<MenuCO> getChild(Long id, List<MenuCO> allMenu) {
        List<MenuCO> childList = allMenu.stream().filter(item -> item.getParentId().equals(id))
                .sorted(Comparator.comparing(MenuCO::getSort)).collect(Collectors.toList());
        // 递归出所有子菜单
        childList.forEach(item -> {
            item.setChildren(getChild(item.getId(), allMenu));
        });
        return childList;
    }
}
