package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.clientobject.TenantIotPlatformCo;
import com.xyy.ebike.management.api.dto.CreateTenantIotPlatformCmd;
import com.xyy.ebike.management.app.TenantIotPlatformService;
import com.xyy.ebike.management.domain.entity.TenantIotPlatformEntity;
import com.xyy.ebike.management.domain.gateway.TenantIotPlatformGateway;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/20 23:48
 */
@Service
public class TenantIotPlatformServiceImpl implements TenantIotPlatformService {

    @Autowired
    private TenantIotPlatformGateway tenantIotPlatformGateway;

    @Override
    public TenantIotPlatformCo createTenantIotPlatform(CreateTenantIotPlatformCmd createTenantIotPlatformCmd) {
        if(createTenantIotPlatformCmd==null){
            return null;
        }
        TenantIotPlatformEntity tenantIotPlatform = new TenantIotPlatformEntity();
        tenantIotPlatform.setIotPlatformAppId(createTenantIotPlatformCmd.getIotPlatformAppId());
        tenantIotPlatform.setIotPlatformAppSecret(createTenantIotPlatformCmd.getIotPlatformAppSecret());
        tenantIotPlatform.setTenantId(createTenantIotPlatformCmd.getTenantId());

        tenantIotPlatformGateway.insert(tenantIotPlatform);
        TenantIotPlatformCo result = ConvertorHelper.copyProperties(tenantIotPlatform, TenantIotPlatformCo.class);
        return result;
    }

    @Override
    public TenantIotPlatformCo queryTenantIotPlatform(String iotPlatformAppId) {
        if(StringUtils.isEmpty(iotPlatformAppId)){
            return null;
        }
        TenantIotPlatformEntity tenantIotPlatform = tenantIotPlatformGateway.queryTenantIotPlatform(iotPlatformAppId);
        TenantIotPlatformCo result = ConvertorHelper.copyProperties(tenantIotPlatform, TenantIotPlatformCo.class);
        return result;
    }

    @Override
    public List<TenantIotPlatformCo> queryAllTenantIotPlatform() {
        List<TenantIotPlatformEntity> tenantIotPlatforms = tenantIotPlatformGateway.selectAllList();
        List<TenantIotPlatformCo> result = ConvertorHelper.convert(tenantIotPlatforms, TenantIotPlatformCo.class);
        return result;
    }
}
