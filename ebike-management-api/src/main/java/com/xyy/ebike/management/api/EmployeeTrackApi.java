package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.EmployeeTrackCo;
import com.xyy.ebike.management.api.dto.EmployeeTrackCmd;
import com.xyy.ebike.management.api.query.EmployeeRealTrackQuery;
import com.xyy.ebike.management.api.query.EmployeeTrackQuery;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/6 17:48
 */
@FeignClient(name = "ebike-management", contextId = "employeeTrack")
public interface EmployeeTrackApi {

    /**
     * 新增
     *
     * @param cmd
     * @return
     */
    @PostMapping("employeeTrack/add")
    Result<Boolean> creat(@RequestBody @Validated EmployeeTrackCmd cmd);


    /**
     * 获取员工轨迹列表
     *
     * @param query
     * @return
     */
    @PostMapping("employeeTrack/getList")
    Result<List<EmployeeTrackCo>> getList(@RequestBody EmployeeTrackQuery query);

    /**
     * 获取实时位置
     * @param query
     * @return
     */
    @PostMapping("employeeTrack/getRealLocal")
    Result<List<EmployeeTrackCo>> getRealLocal(@RequestBody EmployeeRealTrackQuery query);

}
