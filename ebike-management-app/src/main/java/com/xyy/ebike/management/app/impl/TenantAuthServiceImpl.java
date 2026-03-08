package com.xyy.ebike.management.app.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.TenantAuthCo;
import com.xyy.ebike.management.api.dto.CreateTenantAuthCmd;
import com.xyy.ebike.management.api.query.PageQueryTenantAuthQry;
import com.xyy.ebike.management.app.TenantAuthService;
import com.xyy.ebike.management.domain.entity.TenantAuthEntity;
import com.xyy.ebike.management.domain.gateway.TenantAuthGateway;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 23:23
 */
@Service
public class TenantAuthServiceImpl implements TenantAuthService {

    @Autowired
    private TenantAuthGateway tenantAuthGateway;

    @Override
    public TenantAuthCo createTenantAuth(CreateTenantAuthCmd createTenantAuthCmd) {
        if(createTenantAuthCmd==null){
            return null;
        }
        TenantAuthEntity tenantAuth = ConvertorHelper.copyProperties(createTenantAuthCmd,TenantAuthEntity.class);
        tenantAuthGateway.insert(tenantAuth);
        TenantAuthCo tenantAuthCo = ConvertorHelper.copyProperties(tenantAuth, TenantAuthCo.class);
        return tenantAuthCo;
    }

    @Override
    public TenantAuthCo queryTenantAuthByTenantId(String tenantId) {
        if(StringUtils.isEmpty(tenantId)){
            return null;
        }
        TenantAuthEntity tenantAuth = tenantAuthGateway.queryTenantAuthByTenantId(tenantId);
        TenantAuthCo tenantAuthCo = ConvertorHelper.copyProperties(tenantAuth, TenantAuthCo.class);
        return tenantAuthCo;
    }

    @Override
    public PageDTO<TenantAuthCo> pageQuery(PageQueryTenantAuthQry query) {
        if(query==null){
            return null;
        }
        IPage<TenantAuthEntity> page = tenantAuthGateway.pageQuery(query);
        PageDTO<TenantAuthCo> result = ConvertorHelper.convert(page, TenantAuthCo.class);
        return result;
    }

    @Override
    public List<TenantAuthCo> queryAllTenantAuth() {
        List<TenantAuthEntity> tenantAuthList = tenantAuthGateway.selectAllList();
        List<TenantAuthCo> result = ConvertorHelper.convert(tenantAuthList, TenantAuthCo.class);
        return result;
    }


}
