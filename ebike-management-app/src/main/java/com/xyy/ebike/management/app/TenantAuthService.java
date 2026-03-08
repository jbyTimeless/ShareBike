package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.TenantAuthCo;
import com.xyy.ebike.management.api.dto.CreateTenantAuthCmd;
import com.xyy.ebike.management.api.query.PageQueryTenantAuthQry;

import java.util.List;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 23:23
 */
public interface TenantAuthService {

    TenantAuthCo createTenantAuth(CreateTenantAuthCmd createTenantAuthCmd);

    TenantAuthCo queryTenantAuthByTenantId(String tenantId);

    PageDTO<TenantAuthCo> pageQuery(PageQueryTenantAuthQry query);

    List<TenantAuthCo> queryAllTenantAuth();
}
