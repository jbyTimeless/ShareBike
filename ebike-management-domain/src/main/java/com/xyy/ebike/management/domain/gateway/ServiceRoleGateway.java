package com.xyy.ebike.management.domain.gateway;

import java.util.List;
import java.util.Set;

/**
 * @author wxd
 * @date 2021-12-01 14:34
 */
public interface ServiceRoleGateway {

    /**
     * 获取角色关联服务区信息
     *
     * @param roles 角色信息
     * @return 服务区ID
     */
    Long[] getServiceIdsByRole(Set<String> roles);

    Long[] getServiceIdsByRole(Long[] roles);

    Long[] getAllService();

    boolean batchSave(Long roleId, Long[] serviceIds);

    Long[] getUserByServiceId(Long serviceId);

    Long[] getUserByServiceIds(List<Long> serviceIds);

    Long[] getRoleByServiceId(Long serviceId);
}
