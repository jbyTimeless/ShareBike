package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.clientobject.ChangeBatteryConfigCo;
import com.xyy.ebike.management.api.clientobject.InterfacePermissionCo;
import com.xyy.ebike.management.api.clientobject.MoveCarConfigCo;
import com.xyy.ebike.management.api.clientobject.PermissionCo;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.PermissionCmd;
import com.xyy.ebike.management.app.PermissionService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.UserEntity;
import com.xyy.ebike.management.domain.gateway.*;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.ebike.management.domain.gateway.*;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/**
 * @author wxd
 * @date 2021-11-22 15:29
 */
@Service
public class PermissionServiceImpl implements PermissionService {

    @Resource
    private PermissionGateway permissionGateway;

    @Resource
    private UserGateway userGateway;

    @Resource
    private MoveCarGateway moveCarGateway;

    @Resource
    private ChangeBatteryGateway changeBatteryGateway;

    @Resource
    private ServiceRoleGateway serviceRoleGateway;

    @JProfiler
    @Override
    public PermissionCo detail(PermissionCmd cmd) {
        UserEntity user = userGateway.getUserByPin(cmd.getCommandContext().getPin());
        if (StringUtils.isNull(user)) {
            throw new BizException(ManagementMsgCode.USER_NOT_FOUND);
        }
        Set<String> roles = permissionGateway.getRolePermission(user.getId());
        if (StringUtils.isNotEmpty(roles)) {
            PermissionCo permissionCo = new PermissionCo();
            permissionCo.setCodes(permissionGateway.getMenuPermission(user.getId()));
            permissionCo.setChangeBatteryConfigCo(ConvertorHelper.copyProperties(changeBatteryGateway.get(Long.valueOf(roles.iterator().next())), ChangeBatteryConfigCo.class));
            permissionCo.setMoveCarConfigCo(ConvertorHelper.copyProperties(moveCarGateway.get(Long.valueOf(roles.iterator().next())), MoveCarConfigCo.class));
            permissionCo.setServiceIds(serviceRoleGateway.getServiceIdsByRole(roles));
            return permissionCo;
        }
        return null;
    }

    @Override
    public List<InterfacePermissionCo> list(PermissionCmd cmd) {
        return ConvertorHelper.convert(permissionGateway.list(), InterfacePermissionCo.class);
    }

    @Override
    public List<Long> getServiceRoleByPin(BaseCmd baseCmd) {
        UserEntity user = userGateway.getUserByPin(CommandContextHolder.getPin());
        if (StringUtils.isNull(user)) {
            throw new BizException(ManagementMsgCode.USER_NOT_FOUND);
        }
        Set<String> roles = permissionGateway.getRolePermission(user.getId());
        return Arrays.asList(serviceRoleGateway.getServiceIdsByRole(roles));
    }

}
