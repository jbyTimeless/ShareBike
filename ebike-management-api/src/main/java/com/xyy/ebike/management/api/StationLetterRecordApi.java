package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.StationLetterCo;
import com.xyy.ebike.management.api.clientobject.StationLetterDetailCo;
import com.xyy.ebike.management.api.dto.StationLetterCmd;
import com.xyy.ebike.management.api.query.StationLetterQuery;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/21 14:00
 */
@FeignClient(name = "ebike-management", contextId = "stationLetterRecord")
public interface StationLetterRecordApi {

    /**
     * 分页列表
     * @param query
     * @return
     */
    @PostMapping("stationLetterRecord/pageList")
    Result<PageDTO<StationLetterCo>> pageList(@RequestBody StationLetterQuery query);

    /**
     * 根据id获取详情
     * @param cmd
     * @return
     */
    @PostMapping("stationLetterRecord/getById")
    Result<StationLetterDetailCo> getById(@RequestBody @Validated(UpdateGroup.class) StationLetterCmd cmd);
}
