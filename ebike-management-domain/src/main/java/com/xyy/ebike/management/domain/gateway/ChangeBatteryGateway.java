package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.ChangeBatteryConfigEntity;

/**
 * 换电视图Gateway
 * @author wxd
 * @date 2021-11-22 10:42
 */
public interface ChangeBatteryGateway {
    Boolean addOrUpdate(ChangeBatteryConfigEntity entity);

    Boolean update(ChangeBatteryConfigEntity entity);

    ChangeBatteryConfigEntity get(Long roleId);
}
