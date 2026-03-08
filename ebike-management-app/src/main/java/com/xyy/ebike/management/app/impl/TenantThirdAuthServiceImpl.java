package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.TenantThirdAuthCo;
import com.xyy.ebike.management.api.dto.CreateTenantThirdAuthCmd;
import com.xyy.ebike.management.api.query.PageQueryTenantThirdAuthQry;
import com.xyy.ebike.management.app.TenantThirdAuthService;
import com.xyy.ebike.management.domain.entity.TenantThirdAuthEntity;
import com.xyy.ebike.management.domain.gateway.TenantThirdAuthGateway;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 23:22
 */
@Service
public class TenantThirdAuthServiceImpl implements TenantThirdAuthService {

    @Autowired
    private TenantThirdAuthGateway tenantThirdAuthGateway;

    @Override
    public TenantThirdAuthCo createTenantThirdAuth(CreateTenantThirdAuthCmd createTenantThirdAuthCmd) {
        if(createTenantThirdAuthCmd==null){
            return null;
        }
        TenantThirdAuthEntity tenantThirdAuth = ConvertorHelper.copyProperties(createTenantThirdAuthCmd,TenantThirdAuthEntity.class);
        tenantThirdAuthGateway.insert(tenantThirdAuth);
        TenantThirdAuthCo tenantThirdAuthCo = ConvertorHelper.copyProperties(tenantThirdAuth, TenantThirdAuthCo.class);
        return tenantThirdAuthCo;
    }


    @Override
    public TenantThirdAuthCo queryTenantThirdAuthByTenantId(String tenantId) {
        if(StringUtils.isEmpty(tenantId)){
            return null;
        }
        TenantThirdAuthEntity tenantThirdAuth = tenantThirdAuthGateway.queryTenantThirdAuthByTenantId(tenantId);
        TenantThirdAuthCo tenantThirdAuthCo = ConvertorHelper.copyProperties(tenantThirdAuth, TenantThirdAuthCo.class);
        return tenantThirdAuthCo;    }

    @Override
    public PageDTO<TenantThirdAuthCo> pageQuery(PageQueryTenantThirdAuthQry query) {
        if(query==null){
            return null;
        }
        PageDTO<TenantThirdAuthEntity> page = tenantThirdAuthGateway.pageQuery(query);
        PageDTO<TenantThirdAuthCo> result = ConvertorHelper.convert(page, TenantThirdAuthCo.class);
        return result;
    }

    @Override
    public List<TenantThirdAuthCo> queryAllTenantThirdAuth() {
        List<TenantThirdAuthEntity> tenantThirdAuthList = tenantThirdAuthGateway.selectAllList();
        List<TenantThirdAuthCo> result = ConvertorHelper.convert(tenantThirdAuthList, TenantThirdAuthCo.class);
        return result;
    }

    @Override
    public TenantThirdAuthCo queryByType(Integer thirdType) {
        return ConvertorHelper.copyProperties(tenantThirdAuthGateway.queryByType(thirdType),TenantThirdAuthCo.class);
    }
}
