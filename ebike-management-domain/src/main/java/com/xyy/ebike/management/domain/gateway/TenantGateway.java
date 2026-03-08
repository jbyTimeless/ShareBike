package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.TenantEntity;
import com.xyy.ebike.management.domain.query.TenantDomianPageQuery;

import java.util.List;
import java.util.Map;

public interface TenantGateway {

    TenantEntity add(TenantEntity tenant);

    TenantEntity queryTenantByDomain(String domain);

    TenantEntity queryTenantByTenantId(String tenantId);

    PageDTO<TenantEntity> pageQuery(TenantDomianPageQuery query);

    List<TenantEntity> selectAllList();

    Boolean update(TenantEntity copyProperties);

    Map<String,String> selectTenant();

    List<TenantEntity> selectHideShare();
}
