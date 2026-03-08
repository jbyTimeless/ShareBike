package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.domain.entity.TenantIotPlatformEntity;
import com.xyy.ebike.management.domain.gateway.TenantIotPlatformGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.TenantIotPlatform;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.TenantIotPlatformMapper;
import com.xyy.profile.annotation.JProfiler;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TenantIotPlatformGatewayImpl implements TenantIotPlatformGateway {

    @Autowired
    private TenantIotPlatformMapper tenantIotPlatformMapper;

    @JProfiler
    @Override
    public void insert(TenantIotPlatformEntity tenantIotPlatformEntity) {
        if(tenantIotPlatformEntity==null){
            return;
        }
        TenantIotPlatform tenantIotPlatform = ConvertorHelper.copyProperties(tenantIotPlatformEntity, TenantIotPlatform.class);
        tenantIotPlatformMapper.insert(tenantIotPlatform);
    }

    @JProfiler
    @Override
    public TenantIotPlatformEntity queryTenantIotPlatform(String iotPlatformAppId) {
        if(StringUtils.isEmpty(iotPlatformAppId)){
            return null;
        }
        TenantIotPlatform tenantIotPlatform = tenantIotPlatformMapper.selectOne(new LambdaQueryWrapper<TenantIotPlatform>().eq(TenantIotPlatform::getIotPlatformAppId, iotPlatformAppId));
        TenantIotPlatformEntity result = ConvertorHelper.copyProperties(tenantIotPlatform, TenantIotPlatformEntity.class);
        return result;
    }

    @JProfiler
    @Override
    public List<TenantIotPlatformEntity> selectAllList() {
        List<TenantIotPlatform> tenantIotPlatforms = tenantIotPlatformMapper.selectList(null);
        List<TenantIotPlatformEntity> result = ConvertorHelper.convert(tenantIotPlatforms, TenantIotPlatformEntity.class);
        return result;
    }
}
