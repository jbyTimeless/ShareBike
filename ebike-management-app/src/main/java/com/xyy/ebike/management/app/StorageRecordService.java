package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.StorageRecordCO;
import com.xyy.ebike.management.api.clientobject.StorageRecordDetailCO;
import com.xyy.ebike.management.api.dto.StorageRecordWithCodeDto;
import com.xyy.ebike.management.api.dto.StorageRecordWithOuCodeDto;
import com.xyy.ebike.management.api.query.StorageRecordDetailQuery;
import com.xyy.ebike.management.api.query.StorageRecordQuery;

/**
 * @Description 出入库记录service
 * @Author 余孛
 * @Date 2022/5/5 10:22
 */
public interface StorageRecordService {
    Integer operateWithOutCode(StorageRecordWithOuCodeDto dto);

    Integer operateByCode(StorageRecordWithCodeDto dto);

    PageDTO<StorageRecordCO> pageList(StorageRecordQuery query);

    PageDTO<StorageRecordDetailCO> detailList(StorageRecordDetailQuery query);
}
