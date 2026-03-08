package com.xyy.ebike.management.controller;


import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.EmployeeTrackApi;
import com.xyy.ebike.management.api.clientobject.EmployeeTrackCo;
import com.xyy.ebike.management.api.dto.EmployeeTrackCmd;
import com.xyy.ebike.management.api.query.EmployeeRealTrackQuery;
import com.xyy.ebike.management.api.query.EmployeeTrackQuery;
import com.xyy.ebike.management.app.EmployeeTrackService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * 员工轨迹
 * @author liu'li'yi
 * @since 2021-12-06
 */
@RestController
public class EmployeeTrackController implements EmployeeTrackApi {

    @Resource
    private EmployeeTrackService employeeTrackService;

    @Override
    public Result<Boolean> creat(EmployeeTrackCmd cmd) {
        return ResultHelper.success(employeeTrackService.creat(cmd));
    }

    @JProfiler
    @Override
    public Result<List<EmployeeTrackCo>> getList(EmployeeTrackQuery query) {
        return ResultHelper.success(employeeTrackService.getList(query));
    }

    @JProfiler
    @Override
    public Result<List<EmployeeTrackCo>> getRealLocal(EmployeeRealTrackQuery query) {
        return ResultHelper.success(employeeTrackService.getRealLocal(query));
    }

}
