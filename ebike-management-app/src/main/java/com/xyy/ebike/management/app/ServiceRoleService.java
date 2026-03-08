package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.ServiceRoleCO;
import com.xyy.ebike.management.api.dto.IdsCmd;
import com.xyy.ebike.management.api.dto.ServiceRoleCmd;

/**
 * @author liu'li'yi
 * @description
 * @date 2023/04/18 14:08
 */
public interface ServiceRoleService {

    Boolean batchSave(ServiceRoleCmd cmd);

    ServiceRoleCO getServiceIdsByRole(IdsCmd cmd);
}
