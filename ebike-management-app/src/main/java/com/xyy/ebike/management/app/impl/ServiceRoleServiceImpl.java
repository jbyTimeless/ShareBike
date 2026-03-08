package com.xyy.ebike.management.app.impl;

import com.xyy.ebike.management.api.clientobject.ServiceRoleCO;
import com.xyy.ebike.management.api.dto.IdsCmd;
import com.xyy.ebike.management.api.dto.ServiceRoleCmd;
import com.xyy.ebike.management.app.ServiceRoleService;
import com.xyy.ebike.management.domain.gateway.ServiceRoleGateway;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2023/04/18 14:11
 */
@Service
public class ServiceRoleServiceImpl implements ServiceRoleService {

    @Resource
    private ServiceRoleGateway serviceRoleGateway;

    @JProfiler
    @Override
    public Boolean batchSave(ServiceRoleCmd cmd) {
        return serviceRoleGateway.batchSave(cmd.getRoleId(), cmd.getServiceIds());
    }

    @Override
    public ServiceRoleCO getServiceIdsByRole(IdsCmd cmd) {
        Long[] serviceIdsByRole = serviceRoleGateway.getServiceIdsByRole(cmd.getIds().toArray(new Long[cmd.getIds().size()]));
        List<Long> serviceIds = Arrays.asList(serviceIdsByRole);
        ServiceRoleCO serviceRoleCO = new ServiceRoleCO();
        serviceRoleCO.setServiceIds(serviceIds);
        return serviceRoleCO;
    }
}
