package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.CarTagTypeCo;
import com.xyy.ebike.management.api.dto.CarTagBatchCmd;
import com.xyy.ebike.management.api.dto.CarTagTypeCmd;
import com.xyy.ebike.management.api.query.CarTagTypePageQry;
import com.xyy.ebike.management.api.query.CarTagTypeQuery;

import java.util.List;

/**
 * @author ljq
 */
public interface CarTagTypeService {
    List<CarTagTypeCo> carTagTypeList(CarTagTypeQuery carTagTypeQuery);

    void carTagTypeAdd(CarTagTypeCmd carTagTypeAddCmd);

//    void carTagTypeSort(CarTagTypeSortCmd carTagTypeSortCmd);

    void carTagTypeDelete(CarTagTypeCmd carTagTypeCmd);

    List<CarTagTypeCo> allCarTagType();

    void batchEnable(CarTagBatchCmd carTagBatchEnableCmd);

    Integer carTagTypeDeleteBatch(CarTagBatchCmd cmd);

    void update(CarTagTypeCmd cmd);

    PageDTO<CarTagTypeCo> carTagTypePage(CarTagTypePageQry pageQuery);
}
