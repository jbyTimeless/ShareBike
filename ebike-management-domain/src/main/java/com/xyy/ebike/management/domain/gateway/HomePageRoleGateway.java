package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.HomePageRoleEntity;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName HomePageRoleGateway.java
 * @Description
 * @createTime 2022年01月13日 18:03:00
 */
public interface HomePageRoleGateway {
    void addOrUpdate(HomePageRoleEntity copyProperties);

    HomePageRoleEntity getByRoleId(Long id);
}
