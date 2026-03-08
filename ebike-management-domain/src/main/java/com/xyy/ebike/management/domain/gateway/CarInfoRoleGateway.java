package com.xyy.ebike.management.domain.gateway;

import java.util.Collection;
import java.util.Set;

/**
 * @author wxd
 * @date 2022-08-08 14:18
 */
public interface CarInfoRoleGateway {
    Boolean add(Set<String> carIdSet, Long roleId);

    Set<String> list(Collection<String> roleIds);

    Boolean delete(Long roleId);
}
