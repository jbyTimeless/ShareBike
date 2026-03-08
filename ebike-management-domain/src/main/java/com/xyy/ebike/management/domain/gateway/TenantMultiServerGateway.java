package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.TenantMultiServerEntity;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/3/15 20:03
 */
public interface TenantMultiServerGateway {

    List<TenantMultiServerEntity> getAllConfig();

    void create(TenantMultiServerEntity entity);

}
