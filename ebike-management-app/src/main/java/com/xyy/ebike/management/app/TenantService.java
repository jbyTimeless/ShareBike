package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.TenantCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.PageQueryTenantQry;
import com.xyy.ebike.management.api.query.QueryAllTenantQry;

import java.util.List;

public interface TenantService {

    TenantCo createTenant(CreateTenantCmd createTenantCmd);

    TenantCo queryTenantByDomain(String domain);

    TenantCo queryTenantByTenantId(String tenantId);

    PageDTO<TenantCo> pageQuery(PageQueryTenantQry query);

    List<TenantCo> queryAll(QueryAllTenantQry query);

    List<SimpleTenantCO> selectPhoneTenants(String phone, String password);

    Boolean update(TenantUpdateCmd cmd);

    AppConfigCO selectAppConfig(String tenantId);

    void setAppConfig(String tenantId,String json);

    List<TenantCo> getAllSubTenant(BaseCmd cmd);

    List<String> ignore(BaseCmd cmd);
}
