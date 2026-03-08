package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.MoveCarConfigEntity;

/**
 * 换电视图Gateway
 * @author wxd
 * @date 2021-11-22 10:42
 */
public interface MoveCarGateway {
    Boolean addOrUpdate(MoveCarConfigEntity entity);

    Boolean update(MoveCarConfigEntity entity);

    MoveCarConfigEntity get(Long roleId);
}
