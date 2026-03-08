package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.RoleCO;
import com.xyy.ebike.management.api.clientobject.RoleManagementCO;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.RoleBatchUpdateCmd;
import com.xyy.ebike.management.api.dto.RoleCmd;
import com.xyy.ebike.management.api.query.RolePageQuery;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName RoleApi.java
 * @Description
 * @createTime 2021年11月02日 10:36:00
 */
@FeignClient(name = "ebike-management", contextId = "role")
public interface RoleApi {
    @PostMapping("role/add")
    Result<Boolean> create(@RequestBody @Validated(CreateGroup.class) RoleCmd cmd);

    @PostMapping("role/update")
    Result<Boolean> update(@RequestBody @Validated(UpdateGroup.class) RoleCmd cmd);

    @PostMapping("role/del")
    Result<Integer> delete(@RequestBody @Validated(DeleteGroup.class) RoleCmd cmd);

    @PostMapping("role/getPageList")
    Result<PageDTO<RoleCO>> getPageList(@RequestBody RolePageQuery query);

    @PostMapping("role/getById")
    Result<RoleCO> select(@RequestBody @Validated(QueryGroup.class) RoleCmd cmd);

    @PostMapping("role/batchUpdate")
    Result<Integer> batchUpdate(@RequestBody @Validated RoleBatchUpdateCmd cmd);

    @PostMapping("role/list")
    Result<List<RoleCO>> list(@RequestBody RoleCmd cmd);

    /**
     * 禁用启用
     *
     * @param cmd
     * @return
     */
    @PostMapping("role/disableEnabled")
    Result<Boolean> disableEnabled(@RequestBody @Validated(DeleteGroup.class) RoleCmd cmd);

    /**
     * 商家端角色列表
     *
     * @param cmd
     * @return
     */
    @PostMapping("role/appList")
    Result<List<RoleCO>> appList(@RequestBody RoleCmd cmd);

    /**
     * 员工管理-ROOT才能看到
     *
     * @param cmd 入参
     * @return 出参
     */
    @PostMapping("role/management")
    Result<List<RoleManagementCO>> management(@RequestBody RoleCmd cmd);

    /**
     * 获取admin角色
     * @param cmd
     * @return
     */
    @PostMapping("role/getRootRole")
    Result<RoleCO> getRootRole(@RequestBody BaseCmd cmd);
}
