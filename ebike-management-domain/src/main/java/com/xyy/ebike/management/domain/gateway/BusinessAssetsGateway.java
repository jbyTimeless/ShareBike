package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.BusinessAssetsEntity;

/**
 * @author wxd
 * @date 2022-07-22 16:33
 */
public interface BusinessAssetsGateway {
    BusinessAssetsEntity info(String tenantId);
}
