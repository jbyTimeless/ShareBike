package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.AccountCO;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.SubAccountCmd;

import java.util.List;

/**
 * @author wxd
 * @date 2022-07-22 17:40
 */
public interface AccountService {
    AccountCO info(BaseCmd cmd);

    List<AccountCO> list(BaseCmd cmd);

    Boolean addSub(SubAccountCmd cmd);

    List<AccountCO>  listByTenant(BaseCmd cmd);
}
