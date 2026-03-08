package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.ClientUserRepairEntity;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/28 14:18
 */
public interface ClientUserRepairGateway {
    Boolean saveOrUpdate(ClientUserRepairEntity entity);

    ClientUserRepairEntity getByCarModel(String carModel);
}
