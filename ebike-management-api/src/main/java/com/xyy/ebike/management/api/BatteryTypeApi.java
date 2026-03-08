package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.BatteryTypeCo;
import com.xyy.ebike.management.api.dto.BatteryTypeCmd;
import com.xyy.ebike.management.api.query.BatteryTypeQuery;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.Valid;
import java.util.List;


/**
 * 电池型号
 *
 * @author wxd
 * @date 2021-10-27 14:02
 */
@FeignClient(name = "ebike-management", contextId = "batteryType")
public interface BatteryTypeApi {

    /**
     * 新增电池型号
     *, consumes = MediaType.MULTIPART_FORM_DATA_VALUE
     * @param batteryCmd 电池名称
     * @return 返回结果
     */
    @PostMapping(value = "/battery-type/add")
    Result<Integer> add(@Valid @RequestBody BatteryTypeCmd batteryTypeCmd);

    /**
     * 电池类型下拉列表
     * @return
     */
    @PostMapping("battery-type/list")
    Result<List<BatteryTypeCo>> getBatteryTypeList(@RequestBody BatteryTypeQuery query);
}
