package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.PartEntity;

import java.util.List;

/**
 * @Description
 * @Date 2021/12/20
 * @Created HTZ
 */
public interface PartGateway {

    Boolean insert(PartEntity partEntity);

    void insert(String helmet);

    Boolean delete(PartEntity partEntity);

    Boolean update(PartEntity partEntity);

    PartEntity getByHelmet(String helmet);

    void batchInsert(List<PartEntity> partEntities);

}
