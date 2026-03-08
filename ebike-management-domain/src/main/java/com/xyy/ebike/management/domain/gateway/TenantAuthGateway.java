package com.xyy.ebike.management.domain.gateway;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.domain.entity.TenantAuthEntity;

import java.util.List;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 23:23
 */
public interface TenantAuthGateway {

    void insert(TenantAuthEntity tenantAuth);

    TenantAuthEntity queryTenantAuthByTenantId(String tenantId);

    IPage<TenantAuthEntity> pageQuery(PageQuery query);

    List<TenantAuthEntity> selectAllList();
}
