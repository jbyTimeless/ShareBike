package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.DictDataCO;
import com.xyy.ebike.management.api.dto.DictDataCmd;
import com.xyy.ebike.management.api.query.DictDataListQuery;
import com.xyy.ebike.management.api.query.DictDataPageQuery;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;


/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/27 11:03
 */
@FeignClient(name = "ebike-management", contextId = "dictData")
public interface DictDataApi {

    @PostMapping("dictData/add")
    Result<Integer> create(@RequestBody @Validated(CreateGroup.class) DictDataCmd dictDataCmd);

    @PostMapping("dictData/update")
    Result<Integer> update(@RequestBody @Validated(UpdateGroup.class) DictDataCmd dictDataCmd);

    @PostMapping("dictData/delete")
    Result<Integer> delete(@RequestBody @Validated(DeleteGroup.class) DictDataCmd dictDataCmd);

    @PostMapping("dictData/page")
    Result<PageDTO<DictDataCO>> getPageList(@RequestBody DictDataPageQuery dictDataPageQuery);

    @PostMapping("dictData/query")
    Result<List<DictDataCO>> getListByType(@RequestBody @Validated(QueryGroup.class) DictDataCmd dictDataCmd);

    @PostMapping("dictData/getMapByTypes")
    Result<Map<String,List<DictDataCO>>> getMapByTypes(@RequestBody @Validated DictDataListQuery query);
}
