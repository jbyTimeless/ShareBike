package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.xyy.common.utils.ResultHelper;
import com.xyy.ebike.management.domain.gateway.EntityGateway;
import com.xyy.ebike.user.api.EntityApi;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@AllArgsConstructor
public class EntityGatewayImpl implements EntityGateway {

    private final EntityApi entityApi;

    @Override
    public Boolean checkTenantCodeExists(String tenantCode) {
        return ResultHelper.getResultData(entityApi.checkEntityExists(tenantCode));
    }
}
