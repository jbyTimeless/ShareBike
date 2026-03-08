package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.CommandContext;
import com.xyy.ebike.management.domain.entity.TenantCarPackageEntity;
import com.xyy.ebike.management.domain.gateway.TenantCarPackageGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.TenantCarPackageMapper;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * @author wxd
 * @date 2022-01-10 10:59
 */
@Service
public class TenantCarPackageGatewayImpl implements TenantCarPackageGateway {

    @Resource
    private TenantCarPackageMapper tenantCarPackageMapper;

    @JProfiler
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean add(TenantCarPackageEntity entity) {
        CommandContext commandContext = CommandContextHolder.getCommandContext();
        // 先删除
        tenantCarPackageMapper.deleteByTenantId(entity.getTenantId());
        tenantCarPackageMapper.add(entity.getCarPackageId(), entity.getTenantId(), commandContext.getPin(), LocalDateTime.now());
        return true;
    }

    @JProfiler
    @Override
    public TenantCarPackageEntity details(String tenantId) {
        return ConvertorHelper.copyProperties(tenantCarPackageMapper.getByTenantId(tenantId), TenantCarPackageEntity.class);
    }
}
