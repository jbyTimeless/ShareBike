package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.domain.entity.TenantMultiServerEntity;
import com.xyy.ebike.management.domain.gateway.TenantMultiServerGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.TenantMultiServerDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.TenantMultiServerMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/3/15 20:04
 */
@Slf4j
@Service
public class TenantMultiServerGatewayImpl implements TenantMultiServerGateway {

    @Resource
    private TenantMultiServerMapper tenantMultiServerMapper;

    @Override
    public List<TenantMultiServerEntity> getAllConfig() {
        List<TenantMultiServerDO> list = tenantMultiServerMapper.getAllConfig();
        return ConvertorHelper.convert(list,TenantMultiServerEntity.class);
    }

    @Override
    public void create(TenantMultiServerEntity entity) {
        if (entity == null){
            return;
        }
        TenantMultiServerDO tenantMultiServerDO = ConvertorHelper.copyProperties(entity,TenantMultiServerDO.class);
        tenantMultiServerMapper.insert(tenantMultiServerDO);
    }
}
