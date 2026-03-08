package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.co.MainboardCabinetBindCmd;
import com.xyy.ebike.management.api.co.MainboardRequest;
import com.xyy.ebike.management.api.dataobject.MainboardCabinetBindDO;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "ebike-management", contextId = "mainboardCabinetBind")
public interface MainboardCabinetBindApi {



    /**
     * 创建绑定数据
     */
    @PostMapping("/mgt/mainboardCabinetBind/save")
    Result<Boolean> save(@RequestBody MainboardCabinetBindCmd mcb);

    /**
     * 更新绑定数据
     */
    @PostMapping("/mgt/mainboardCabinetBind/update")
    Result<Boolean> update(@RequestBody MainboardRequest request);

    @PostMapping("/mgt/mainboardCabinetBind/saveOrUpdate")
    Result<Boolean> saveOrUpdate(@RequestBody MainboardCabinetBindCmd mcb);

    @PostMapping("/mgt/mainboardCabinetBind/deleteBind")
    Result<Boolean> deleteBind(@RequestBody MainboardCabinetBindCmd mcb);

    /**
     * 根据id列表删除数据
     * @param ids id列表 1,2,3,...
     */
    @DeleteMapping("/mgt/mainboardCabinetBind/deleteByIds/{ids}")
    Result<Boolean> deleteByIds(@PathVariable("ids") String ids);


    /**
     * 根据字段查询单条数据
     * @param mcb 传递的字段
     */
    @PostMapping("/mgt/mainboardCabinetBind/selectOneByField")
    Result<MainboardCabinetBindDO> selectOneByField(@RequestBody MainboardCabinetBindDO mcb);

    /**
     * 根据字段查询所有数据
     * @param mcb 传递的字段
     */
    @PostMapping("/mgt/mainboardCabinetBind/selectListByField")
    Result<List<MainboardCabinetBindDO>> selectListByField(@RequestBody MainboardCabinetBindDO mcb);

}
