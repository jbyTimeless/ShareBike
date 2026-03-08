package com.xyy.ebike.management.controller;


import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.DictDataApi;
import com.xyy.ebike.management.api.dto.DictDataCmd;
import com.xyy.ebike.management.api.clientobject.DictDataCO;
import com.xyy.ebike.management.api.query.DictDataListQuery;
import com.xyy.ebike.management.api.query.DictDataPageQuery;
import com.xyy.ebike.management.app.DictDataService;


import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 字典数据表 前端控制器
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-26
 */
@RestController
public class DictDataController implements DictDataApi {

    @Autowired
    private DictDataService dictDataService;

    @JProfiler
    @Override
    public Result<Integer> create(DictDataCmd dictDataCmd) {
        return ResultHelper.success(dictDataService.create(dictDataCmd));
    }

    @JProfiler
    @Override
    public Result<Integer> update(DictDataCmd dictDataCmd) {
        return ResultHelper.success(dictDataService.update(dictDataCmd));
    }

    @JProfiler
    @Override
    public Result<Integer> delete(DictDataCmd dictDataCmd) {
        return ResultHelper.success(dictDataService.delete(dictDataCmd.getId()));
    }

    @JProfiler
    @Override
    public Result<PageDTO<DictDataCO>> getPageList(DictDataPageQuery dictDataPageQuery) {
        return ResultHelper.success(dictDataService.getPageList(dictDataPageQuery));
    }

    @JProfiler
    @Override
    public Result<List<DictDataCO>> getListByType(DictDataCmd dictDataCmd) {
        return ResultHelper.success(dictDataService.getListByType(dictDataCmd.getType()));
    }

    @JProfiler
    @Override
    public Result<Map<String, List<DictDataCO>>> getMapByTypes(DictDataListQuery query) {
        return ResultHelper.success(dictDataService.getMapByTypes(query));
    }
}
