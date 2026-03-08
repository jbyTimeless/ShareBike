package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.StationLetterCo;
import com.xyy.ebike.management.api.dto.StationLetterCmd;
import com.xyy.ebike.management.api.query.StationLetterQuery;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 站内信
 * @author liu'li'yi
 * @description
 * @date 2022/2/18 9:59
 */
@FeignClient(name = "ebike-management", contextId = "stationLetter")
public interface StationLetterApi {

    /**
     * 新增
     * @param cmd
     * @return
     */
    @PostMapping("stationLetter/add")
    Result<Long> create(@RequestBody StationLetterCmd cmd);

    /**
     * 删除
     * @param cmd
     * @return
     */
    @PostMapping("stationLetter/delete")
    Result delete(@RequestBody @Validated(DeleteGroup.class) StationLetterCmd cmd);

    /**
     * 修改
     * @param cmd
     * @return
     */
    @PostMapping("stationLetter/update")
    Result update(@RequestBody @Validated(UpdateGroup.class) StationLetterCmd cmd);

    /**
     * 根据id查询
     * @param cmd
     * @return
     */
    @PostMapping("stationLetter/selectById")
    Result<StationLetterCo> selectById(@RequestBody @Validated(DeleteGroup.class) StationLetterCmd cmd);

    /**
     * 分页列表
     * @param query
     * @return
     */
    @PostMapping("stationLetter/pageList")
    Result<PageDTO<StationLetterCo>> pageList(@RequestBody StationLetterQuery query);

    /**
     * 发送站内信
     * @param cmd
     * @return
     */
    @PostMapping("stationLetter/sendStationLetter")
    Result sendStationLetter(@RequestBody @Validated(QueryGroup.class) StationLetterCmd cmd);
}
