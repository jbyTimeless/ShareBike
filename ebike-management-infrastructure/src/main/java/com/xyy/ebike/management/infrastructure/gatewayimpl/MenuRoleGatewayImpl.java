package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.domain.entity.MenuRoleEntity;
import com.xyy.ebike.management.domain.gateway.MenuRoleGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.MenuRoleDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.MenuRoleMapper;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author wxd
 * @date 2021-12-21 09:42
 */
@Service
public class MenuRoleGatewayImpl extends ServiceImpl<MenuRoleMapper, MenuRoleDO> implements MenuRoleGateway {

    @Resource
    private MenuRoleMapper menuRoleMapper;

    @JProfiler
    @Override
    public List<MenuRoleEntity> list(MenuRoleEntity copyProperties) {
        return ConvertorHelper.convert(menuRoleMapper.selectList(new LambdaQueryWrapper<MenuRoleDO>()), MenuRoleEntity.class);
    }

    @JProfiler
    @Override
    public List<MenuRoleEntity> listByMenuIds(List<Long> menuIds) {

        return ConvertorHelper.convert(menuRoleMapper.selectList(new LambdaQueryWrapper<MenuRoleDO>().in(MenuRoleDO::getMenuId, menuIds)), MenuRoleEntity.class);
    }

    @Override
    public boolean batchSave(Long roleId, Long[] menuIds) {
        List<MenuRoleDO> list = new ArrayList<>();
        for (int i = 0; i < menuIds.length; i++) {
            list.add(new MenuRoleDO().setRoleId(roleId).setMenuId(menuIds[i]));
        }
        return this.saveBatch(list);
    }
}
