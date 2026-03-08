package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.CarTagRecordAddCo;
import com.xyy.ebike.management.api.clientobject.CarTagRecordCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.CarTagListQuery;
import com.xyy.ebike.management.api.query.CarTagRecordPageQuery;

import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/5/23 17:17
 */
public interface CarTagRecordService {

    PageDTO<CarTagRecordCo> carTagRecordPage(CarTagRecordPageQuery carTagRecordPageQuery);

    List<CarTagRecordCo> carTagRecordList(CarTagListQuery carTagListQuery);

    Integer carTagRecordDel(CarTagRecordDelCmd carTagRecordDelCmd);

    CarTagRecordAddCo carTagRecordAdd(CarTagRecordAddCmd carTagRecordAddCmd);

    CarTagRecordAddCo carTagRecordAddList(CarTagRecordBatchAddCmd cmd);

    CarTagRecordAddCo carTagRecordRemoveList(CarTagRecordBatchRemoveCmd cmd);

    Integer carTagTaskClose(CarTagTaskCloseCmd carTagTaskCloseCmd);

    void carTagRecordAddCarIdTypeIdsAsync(CarTagRecordAddCarIdTypeIdsCmd carTagRecordAddCmd);

    void carTagRecordRemoveCarIdTypeIdsAsync(CarTagRecordAddCarIdTypeIdsCmd carTagRecordAddCmd);
}
