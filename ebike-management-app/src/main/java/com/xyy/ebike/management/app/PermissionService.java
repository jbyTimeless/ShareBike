package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.InterfacePermissionCo;
import com.xyy.ebike.management.api.clientobject.PermissionCo;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.PermissionCmd;

import java.util.List;

/**
 * @author wxd
 * @date 2021-11-22 15:29
 */
public interface PermissionService {
    PermissionCo detail(PermissionCmd cmd);

    List<InterfacePermissionCo> list(PermissionCmd cmd);

    List<Long> getServiceRoleByPin(BaseCmd baseCmd);
}
