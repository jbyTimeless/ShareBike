package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.CarTagRecordAddCo;
import com.xyy.ebike.management.api.clientobject.CarTagRecordCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.CarTagListQuery;
import com.xyy.ebike.management.api.query.CarTagRecordPageQuery;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * @author ljq
 */
@FeignClient(name = "ebike-management", contextId = "CarTagRecordApi")
public interface CarTagRecordApi {

    /**
     * 带条件分页查询车辆标签记录
     * @param carTagRecordPageQuery
     * @return
     */
    @PostMapping("/carTag/record/page")
    Result<PageDTO<CarTagRecordCo>> carTagRecordPage(@RequestBody CarTagRecordPageQuery carTagRecordPageQuery);

    /**
     * 带条件分页查询车辆标签记录
     * @param carTagListQuery
     * @return
     */
    @RequestMapping("/carTag/record/list")
    Result<List<CarTagRecordCo>> carTagRecordList(@RequestBody CarTagListQuery carTagListQuery);

    /**
     * 批量删除车辆标签记录 (2022/11/16 删除改为取消标签，记录保留)
     * @param carTagRecordDelCmd
     * @return
     */
    @PostMapping("/carTag/record/del")
    Result<Integer> carTagRecordDel(@RequestBody CarTagRecordDelCmd carTagRecordDelCmd);

    /**
     * 车辆添加车辆标签
     * @param carTagRecordAddCmd
     * @return
     */
    @PostMapping("/carTag/record/add")
    Result<CarTagRecordAddCo> carTagRecordAdd(@RequestBody CarTagRecordAddCmd carTagRecordAddCmd);

    /**
     * 车辆批量添加车辆标签
     * @param carTagRecordAddCmd
     * @return
     */
    @PostMapping("/carTag/record/addList")
    Result<CarTagRecordAddCo> carTagRecordAddList(@RequestBody CarTagRecordBatchAddCmd carTagRecordAddCmd);


    /**
     * 车辆批量删除车辆标签
     * @param carTagRecordAddCmd
     * @return
     */
    @PostMapping("/carTag/record/removeList")
    Result<CarTagRecordAddCo> carTagRecordRemoveList(@RequestBody CarTagRecordBatchRemoveCmd carTagRecordAddCmd);

    /**
     * 车辆批量添加车辆标签
     *
     * @param carTagRecordAddCmd
     * @return
     */
    @PostMapping("/carTag/record/addCarIdTypeIds/Async")
    Result<CarTagRecordAddCo> carTagRecordAddCarIdTypeIdsAsync(@RequestBody CarTagRecordAddCarIdTypeIdsCmd carTagRecordAddCmd);


    /**
     * 车辆批量删除车辆标签
     *
     * @param carTagRecordAddCmd
     * @return
     */
    @PostMapping("/carTag/record/removeCarIdTypeIds/Async")
    Result<Integer> carTagRecordRemoveCarIdTypeIdsAsync(@RequestBody CarTagRecordAddCarIdTypeIdsCmd carTagRecordAddCmd);

    /**
     * 车辆标签任务闭合
     * @param carTagTaskCloseCmd
     * @return
     */
    @PostMapping("/carTag/record/task/close")
    Result<Integer> carTagTaskClose(@RequestBody CarTagTaskCloseCmd carTagTaskCloseCmd);
}
