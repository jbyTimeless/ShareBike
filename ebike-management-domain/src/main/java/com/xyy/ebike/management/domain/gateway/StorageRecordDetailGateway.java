package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.StorageRecordDetailEntity;
import com.xyy.ebike.management.domain.query.RecordDetailDomainQuery;

import java.util.List;

/**
 * @Description 出入库记录信息明细gateway
 * @Author 余孛
 * @Date 2022/5/7 14:37
 */
public interface StorageRecordDetailGateway {
    void bathSave(List<StorageRecordDetailEntity> storageRecordDetailEntityList);

    PageDTO<StorageRecordDetailEntity> detailList(RecordDetailDomainQuery query);
}
