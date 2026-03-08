package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.CarTagTypeCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.CarTagBatchCmd;
import com.xyy.ebike.management.api.dto.CarTagTypeCmd;
import com.xyy.ebike.management.api.query.CarTagTypePageQry;
import com.xyy.ebike.management.api.query.CarTagTypeQuery;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * 车辆标签
 * @author ljq
 */
@FeignClient(name = "ebike-management", contextId = "CarTagTypeApi")
public interface CarTagTypeApi {

    /**
     * 查询车辆标签类型列表
     * @param carTagTypeQuery
     * @return
     */
    @PostMapping("/carTag/type/list")
    Result<List<CarTagTypeCo>> carTagTypeList(@RequestBody CarTagTypeQuery carTagTypeQuery);

    /**
     * 查询车辆标签类型分页
     * @param pageQuery
     * @return
     */
    @PostMapping("/carTag/type/page")
    Result<PageDTO<CarTagTypeCo>> carTagTypePage(@RequestBody CarTagTypePageQry pageQuery);

    /**
     * 查询所有标签，包括已删除
     * @param baseCmd
     * @return
     */
    @PostMapping("/carTag/type/all")
    Result<List<CarTagTypeCo>> allCarTagType(@RequestBody BaseCmd baseCmd);

    /**
     * 批量启用禁用
     * @param carTagBatchEnableCmd
     * @return
     */
    @PostMapping("/carTag/type/batchEnable")
    Result<Integer> batchEnable(@RequestBody CarTagBatchCmd carTagBatchEnableCmd);

    /**
     * 添加车辆标签类型
     * @param carTagTypeAddCmd
     * @return
     */
    @PostMapping("/carTag/type/add")
    Result<Integer> carTagTypeAdd(@RequestBody CarTagTypeCmd carTagTypeAddCmd);

    /**
     * 修改标签类型
     * @param cmd
     * @return
     */
    @PostMapping("/carTag/type/update")
    Result<Integer> update(@RequestBody CarTagTypeCmd cmd);

//    /**
//     * 车辆标签排序
//     * @param carTagTypeSortCmd
//     * @return
//     */
//    @RequestMapping("/carTag/type/sort")
//    CabResult<Integer> carTagTypeSort(@RequestBody CarTagTypeSortCmd carTagTypeSortCmd);


    /**
     * 车辆标签删除
     * @param carTagTypeCmd
     * @return
     */
    @PostMapping("/carTag/type/delete")
    Result<Integer> carTagTypeDelete(@RequestBody CarTagTypeCmd carTagTypeCmd);

    /**
     * 车辆标签批量删除
     * @param cmd
     * @return
     */
    @PostMapping("/carTag/type/delete/batch")
    Result<Integer> deleteBatch(@RequestBody CarTagBatchCmd cmd);

}
