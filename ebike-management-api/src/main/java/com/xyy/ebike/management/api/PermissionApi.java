package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.InterfacePermissionCo;
import com.xyy.ebike.management.api.clientobject.PermissionCo;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.PermissionCmd;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * 用户权限
 *
 * @author wxd
 * @date 2021-11-22 15:22
 */
@FeignClient(name = "ebike-management", contextId = "permission")
public interface PermissionApi {

    /**
     * 获取权限详情
     *
     * @param cmd 入参
     * @return 权限详情
     */
    @PostMapping("permission/detail")
    @JProfiler
    Result<PermissionCo> detail(@RequestBody PermissionCmd cmd);

    /**
     * 获取用户服务区权限
     * @param baseCmd
     * @return
     */
    @PostMapping("permission/getServiceRoleByPin")
    @JProfiler
    Result<List<Long>> getServiceRoleByPin(@RequestBody BaseCmd baseCmd);

    @PostMapping("permission/list")
    @JProfiler
    Result<List<InterfacePermissionCo>> list(@RequestBody PermissionCmd cmd);

}
