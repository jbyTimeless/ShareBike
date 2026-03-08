package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.StorageBatchEntity;

/**
 * @Description 批次信息gateway
 * @Author 余孛
 * @Date 2022/5/6 15:01
 */
public interface StorageBatchGateway {
    Long add(StorageBatchEntity entity);

    Integer update(StorageBatchEntity entity);
}
