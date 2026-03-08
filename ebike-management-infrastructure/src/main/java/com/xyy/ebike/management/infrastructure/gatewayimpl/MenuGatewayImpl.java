package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.InterfacePermissionEntity;
import com.xyy.ebike.management.domain.entity.MenuEntity;
import com.xyy.ebike.management.domain.entity.RoleEntity;
import com.xyy.ebike.management.domain.gateway.MenuGateway;
import com.xyy.ebike.management.domain.gateway.RoleGateway;
import com.xyy.ebike.management.domain.query.MenuDomainQuery;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.MenuDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.MenuRoleDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.MenuMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.MenuRoleMapper;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/4 9:52
 */
@Service
public class MenuGatewayImpl implements MenuGateway {

    @Autowired
    private MenuMapper menuMapper;

    @Resource
    private MenuRoleMapper menuRoleMapper;

    @Resource
    private RoleGateway roleGateway;

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.MENU_ADD)
    @Transactional
    public Integer create(MenuEntity entity) {
        // 菜单新增成功后，关联上admin的角色
        MenuDO menuDO = ConvertorHelper.copyProperties(entity, MenuDO.class);
        int count = menuMapper.insert(menuDO);
        RoleEntity role = roleGateway.getRootRole();
        if (role != null && role.getId() != null) {
            MenuRoleDO menuRoleDO = new MenuRoleDO().setRoleId(role.getId()).setMenuId(menuDO.getId());
            menuRoleDO.setTenantId(role.getTenantId());
            menuRoleMapper.insert(menuRoleDO);
        }
        return count;
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.MENU_UPDATE)
    public Integer update(MenuEntity entity) {
        return menuMapper.updateById(ConvertorHelper.copyProperties(entity, MenuDO.class));
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.MENU_DELETE)
    public Integer delete(Long id) {
        return menuMapper.deleteById(id);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.MENU_LIST)
    public List<MenuEntity> getAllMenu(MenuDomainQuery query) {
        List<MenuDO> allMenu = menuMapper.selectList(new LambdaQueryWrapper<MenuDO>()
                .eq(StringUtils.isNotEmpty(query.getName()), MenuDO::getName, query.getName())
                .eq(StringUtils.isNotNull(query.getStatus()), MenuDO::getStatus, query.getStatus())
                .eq(StringUtils.isNotEmpty(query.getType()), MenuDO::getType, query.getType())
        );
        return ConvertorHelper.convert(allMenu, MenuEntity.class);
    }

    @Override
    public List<MenuEntity> getMenuTreeByRoleId(Long roleId) {
        Long[] menuIds = menuRoleMapper.selectList(new LambdaQueryWrapper<MenuRoleDO>().eq(MenuRoleDO::getRoleId, roleId)).
                stream().map(MenuRoleDO::getMenuId).toArray(Long[]::new);
        return StringUtils.isEmpty(menuIds) ? new ArrayList<>() : ConvertorHelper.convert(menuMapper.selectList(new LambdaQueryWrapper<MenuDO>().in(MenuDO::getId, menuIds).ne(MenuDO::getType, 4)), MenuEntity.class);
    }

    @Override
    public List<MenuEntity> getMenuTreeByRoleIds(Long[] roleId) {
        LambdaQueryWrapper<MenuRoleDO> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isEmpty(roleId)) {
            wrapper.eq(MenuRoleDO::getRoleId, null);
        } else {
            wrapper.in(MenuRoleDO::getRoleId, roleId);
        }
        Long[] menuIds = menuRoleMapper.selectList(wrapper).
                stream().map(MenuRoleDO::getMenuId).toArray(Long[]::new);
        return StringUtils.isEmpty(menuIds) ? new ArrayList<>() : ConvertorHelper.convert(menuMapper.selectList(new LambdaQueryWrapper<MenuDO>().in(MenuDO::getId, menuIds).ne(MenuDO::getType, 4)), MenuEntity.class);
    }

    @JProfiler
    @Override
    public List<MenuEntity> list(MenuEntity entity) {
        return ConvertorHelper.convert(menuMapper.selectList(new LambdaQueryWrapper<MenuDO>().eq(MenuDO::getType, 4)), MenuEntity.class);
    }

    @JProfiler
    @Override
    public List<MenuEntity> getListByPerms(List<String> perms) {
        return ConvertorHelper.convert(menuMapper.selectList(new LambdaQueryWrapper<MenuDO>().in(MenuDO::getPerms, perms)), MenuEntity.class);
    }

    @Override
    public Collection<String> selectMenuPermsByUserId(Long userId) {
        return menuMapper.selectMenuPermsByUserId(userId);
    }

    @Override
    public List<InterfacePermissionEntity> selectInterfacePermission() {
        return menuMapper.selectInterfacePermission();
    }
}
