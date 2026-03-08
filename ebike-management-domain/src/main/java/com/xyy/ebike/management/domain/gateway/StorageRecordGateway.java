package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.StorageRecordEntity;
import com.xyy.ebike.management.domain.query.RecordDomainQuery;

/**
 * @Description 出入库记录gateway
 * @Author 余孛
 * @Date 2022/5/7 13:39
 */
public interface StorageRecordGateway {
    Long add(StorageRecordEntity storageRecordEntity);

    PageDTO<StorageRecordEntity> pageList(RecordDomainQuery query);
}
