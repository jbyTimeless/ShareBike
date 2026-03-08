package com.xyy.ebike.management.controller;


import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.CommandContext;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.DictTypeApi;
import com.xyy.ebike.management.api.clientobject.DictTypeCO;
import com.xyy.ebike.management.api.dto.DictTypeCmd;
import com.xyy.ebike.management.api.query.DictTypePageQuery;
import com.xyy.ebike.management.api.query.DictTypeQuery;
import com.xyy.ebike.management.app.DictTypeService;


import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 字典类型表 前端控制器
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-26
 */
@RestController
public class DictTypeController implements DictTypeApi {

    @Autowired
    private DictTypeService dictTypeService;

    @JProfiler
    @Override
    public Result<Integer> create(DictTypeCmd dictTypeCmd) {
        return ResultHelper.success(dictTypeService.create(dictTypeCmd));
    }

    @JProfiler
    @Override
    public Result<Integer> update(DictTypeCmd dictTypeCmd) {
        return ResultHelper.success(dictTypeService.update(dictTypeCmd));
    }

    @JProfiler
    @Override
    public Result<Integer> delete(DictTypeCmd dictTypeCmd) {
        return ResultHelper.success(dictTypeService.delete(dictTypeCmd.getId()));
    }

    @JProfiler
    @Override
    public Result<PageDTO<DictTypeCO>> getPageList(DictTypePageQuery dictTypePageQuery) {
        CommandContext c = CommandContextHolder.getCommandContext();
        System.out.println(c.toString());
        return ResultHelper.success(dictTypeService.getPageList(dictTypePageQuery));
    }

    @JProfiler
    @Override
    public Result<List<DictTypeCO>> getList(DictTypeQuery dictTypeQuery) {
        return ResultHelper.success(dictTypeService.getList(dictTypeQuery));
    }
}
