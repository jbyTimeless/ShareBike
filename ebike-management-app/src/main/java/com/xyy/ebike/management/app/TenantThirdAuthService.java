package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.TenantThirdAuthCo;
import com.xyy.ebike.management.api.dto.CreateTenantThirdAuthCmd;
import com.xyy.ebike.management.api.query.PageQueryTenantThirdAuthQry;

import java.util.List;

public interface TenantThirdAuthService {

    TenantThirdAuthCo createTenantThirdAuth(CreateTenantThirdAuthCmd createTenantThirdAuthCmd);

    TenantThirdAuthCo queryTenantThirdAuthByTenantId(String tenantId);

    PageDTO<TenantThirdAuthCo> pageQuery(PageQueryTenantThirdAuthQry query);

    List<TenantThirdAuthCo> queryAllTenantThirdAuth();

    TenantThirdAuthCo queryByType(Integer thirdType);
}
