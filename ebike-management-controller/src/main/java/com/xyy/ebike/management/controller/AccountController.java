package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.AccountApi;
import com.xyy.ebike.management.api.clientobject.AccountCO;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.SubAccountCmd;
import com.xyy.ebike.management.app.AccountService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author wxd
 * @date 2022-07-22 17:39
 */
@RestController
public class AccountController implements AccountApi {

    @Resource
    private AccountService accountService;

    @JProfiler
    @Override
    public Result<AccountCO> info(BaseCmd cmd) {
        return ResultHelper.success(accountService.info(cmd));
    }

    @Override
    public Result<List<AccountCO>> list(BaseCmd cmd) {
        return ResultHelper.success(accountService.list(cmd));
    }

    @Override
    public Result<Boolean> add(SubAccountCmd cmd) {
        return ResultHelper.success(accountService.addSub(cmd));
    }

    @Override
    public Result<List<AccountCO>> listByTenant(BaseCmd cmd) {
        return ResultHelper.success(accountService.listByTenant(cmd));
    }
}
