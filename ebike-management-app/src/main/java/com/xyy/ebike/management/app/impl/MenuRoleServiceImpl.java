package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.clientobject.MenuRoleCO;
import com.xyy.ebike.management.api.clientobject.MenuRoleCmd;
import com.xyy.ebike.management.app.MenuRoleService;
import com.xyy.ebike.management.domain.entity.MenuRoleEntity;
import com.xyy.ebike.management.domain.gateway.MenuRoleGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author wxd
 * @date 2021-12-21 09:42
 */
@Service
public class MenuRoleServiceImpl implements MenuRoleService {

    @Resource
    private MenuRoleGateway menuRoleGateway;

    @JProfiler
    @Override
    public List<MenuRoleCO> list(MenuRoleCmd cmd) {
        return ConvertorHelper.convert(menuRoleGateway.list(ConvertorHelper.copyProperties(cmd, MenuRoleEntity.class)), MenuRoleCO.class);
    }
}
