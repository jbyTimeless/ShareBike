package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.domain.entity.TenantAuthEntity;
import com.xyy.ebike.management.domain.gateway.TenantAuthGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.TenantAuth;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.TenantAuthMapper;
import com.xyy.profile.annotation.JProfiler;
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
public class TenantAuthGatewayImpl implements TenantAuthGateway {

    @Autowired
    private TenantAuthMapper tenantAuthMapper;

    @JProfiler
    @Override
    public void insert(TenantAuthEntity tenantAuthEntity) {
        if(tenantAuthEntity==null){
            return;
        }
        TenantAuth tenantAuth = ConvertorHelper.copyProperties(tenantAuthEntity, TenantAuth.class);
        tenantAuthMapper.insert(tenantAuth);
    }

    @JProfiler
    @Override
    public TenantAuthEntity queryTenantAuthByTenantId(String tenantId) {
        if(StringUtils.isEmpty(tenantId)){
            return null;
        }
        TenantAuth tenantAuth = tenantAuthMapper.selectOne(new LambdaQueryWrapper<TenantAuth>().eq(TenantAuth::getTenantId, tenantId));
        TenantAuthEntity tenantAuthEntity = ConvertorHelper.copyProperties(tenantAuth, TenantAuthEntity.class);
        return tenantAuthEntity;
    }

    @JProfiler
    @Override
    public IPage<TenantAuthEntity> pageQuery(PageQuery query) {
        if(query==null){
            return null;
        }
        IPage<TenantAuth> page = tenantAuthMapper.selectPage(ConvertorHelper.convert(query), null);
        IPage<TenantAuthEntity> result = ConvertorHelper.convertIPageData(page, TenantAuthEntity.class);
        return result;
    }

    @JProfiler
    @Override
    public List<TenantAuthEntity> selectAllList() {
        List<TenantAuth> tenantAuthList = tenantAuthMapper.selectList(null);
        List<TenantAuthEntity> result = ConvertorHelper.convert(tenantAuthList, TenantAuthEntity.class);
        return result;
    }
}
