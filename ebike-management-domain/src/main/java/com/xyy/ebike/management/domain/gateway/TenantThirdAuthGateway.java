package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.domain.entity.TenantThirdAuthEntity;

import java.util.List;

public interface TenantThirdAuthGateway {

    void insert(TenantThirdAuthEntity entity);

    TenantThirdAuthEntity queryTenantThirdAuthByTenantId(String tenantId);

    PageDTO<TenantThirdAuthEntity> pageQuery(PageQuery query);

    List<TenantThirdAuthEntity> selectAllList();

    TenantThirdAuthEntity queryByType(Integer thirdType);
}
