package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.AccountCO;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.SubAccountCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author wxd
 * @date 2022-07-22 17:37
 */
@FeignClient(name = "ebike-management", contextId = "account")
public interface AccountApi {

    /**
     * 账户详情
     *
     * @param cmd
     * @return
     */
    @PostMapping("account/info")
    public Result<AccountCO> info(@RequestBody BaseCmd cmd);

    /**
     * 账户列表
     */
    @PostMapping("account/list")
    public Result<List<AccountCO>> list(@RequestBody BaseCmd cmd);

    /**
     * 账户新增
     * @param cmd
     * @return
     */
    @PostMapping("account/add")
    public Result<Boolean> add(@RequestBody SubAccountCmd cmd);

    /**
     * 账户列表
     */
    @PostMapping("account/listByTenant")
    public Result<List<AccountCO>> listByTenant(@RequestBody BaseCmd cmd);
}
