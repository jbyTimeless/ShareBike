package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.DictTypeCO;
import com.xyy.ebike.management.api.dto.DictTypeCmd;
import com.xyy.ebike.management.api.query.DictTypePageQuery;
import com.xyy.ebike.management.api.query.DictTypeQuery;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/26 16:22
 */
@FeignClient(name = "ebike-management", contextId = "dictType")
public interface DictTypeApi {

    @PostMapping("dictType/add")
    Result<Integer> create(@RequestBody @Validated(CreateGroup.class) DictTypeCmd dictTypeCmd);

    @PostMapping("dictType/update")
    Result<Integer> update(@RequestBody @Validated(UpdateGroup.class) DictTypeCmd dictTypeCmd);

    @PostMapping("dictType/delete")
    Result<Integer> delete(@RequestBody @Validated(DeleteGroup.class) DictTypeCmd dictTypeCmd);

    @PostMapping("dictType/page")
    Result<PageDTO<DictTypeCO>> getPageList(@RequestBody DictTypePageQuery dictTypePageQuery);

    @PostMapping("dictType/list")
    Result<List<DictTypeCO>> getList(@RequestBody DictTypeQuery dictTypeQuery);
}
