package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.clientobject.TenantMultiServerCo;
import com.xyy.ebike.management.api.dto.TenantMultiServerCmd;
import com.xyy.ebike.management.api.dto.TenantMultiServerQry;
import com.xyy.ebike.management.app.TenantMultiServerService;
import com.xyy.ebike.management.domain.entity.TenantMultiServerEntity;
import com.xyy.ebike.management.domain.gateway.TenantMultiServerGateway;
import com.xyy.ebike.management.domain.gateway.refresh.TenantMultiServerManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 租户中台服务绑定关系 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-03-15
 */
@Slf4j
@Service
public class TenantMultiServerServiceImpl implements TenantMultiServerService {

    @Resource
    private TenantMultiServerGateway tenantMultiServerGateway;

    @Resource
    private TenantMultiServerManager tenantMultiServerManager;

    @Override
    public TenantMultiServerCo getAllConfigByTenantId(TenantMultiServerQry cmd) {
        TenantMultiServerEntity entity = tenantMultiServerManager.getTenantMulti(cmd.getTenantId());
        return ConvertorHelper.copyProperties(entity, TenantMultiServerCo.class);
    }

    @Override
    public void create(TenantMultiServerCmd cmd) {
        tenantMultiServerGateway.create(ConvertorHelper.copyProperties(cmd, TenantMultiServerEntity.class));
    }

    @Override
    public List<TenantMultiServerCo> getAllConfig() {
        List<TenantMultiServerCo> list = new ArrayList<>();
        Map<String, TenantMultiServerEntity> configMap = tenantMultiServerManager.getAllTenantMulti();
        if (configMap.isEmpty()) {
            return list;
        }
        for (String key : configMap.keySet()) {
            list.add(ConvertorHelper.copyProperties(configMap.get(key),TenantMultiServerCo.class));
        }
        return list;
    }
}
