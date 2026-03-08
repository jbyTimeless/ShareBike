package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.StorageComponentCO;
import com.xyy.ebike.management.api.clientobject.StorageComponentAppCO;
import com.xyy.ebike.management.api.clientobject.StorageImportExcelCO;
import com.xyy.ebike.management.api.dto.StorageComponentDto;
import com.xyy.ebike.management.api.dto.StorageComponentEditDto;
import com.xyy.ebike.management.api.query.StorageComponentNoQuery;
import com.xyy.ebike.management.api.query.StorageComponentQuery;

/**
 * @Description 配件信息服务
 * @Author 余孛
 * @Date 2022/5/5 10:18
 */
public interface StorageComponentService {

    StorageImportExcelCO add(StorageComponentDto storageComponentDto, Long storageComponentId);

    StorageImportExcelCO addRfid(StorageComponentDto storageComponentDto, Long storageComponentId);


    PageDTO<StorageComponentCO> pageList(StorageComponentQuery query);

    StorageComponentAppCO queryByComponentNo(StorageComponentNoQuery query);

    Integer edit(StorageComponentEditDto storageComponentEditDto);
}
