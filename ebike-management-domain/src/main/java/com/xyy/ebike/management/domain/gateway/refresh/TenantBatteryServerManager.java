package com.xyy.ebike.management.domain.gateway.refresh;

import com.xyy.ebike.management.domain.entity.TenantBatteryServerEntity;
import com.xyy.ebike.management.domain.gateway.BatteryGateway;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.annotation.DependsOn;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author liu'jia'qing
 * @description
 * @date 2022/8/30 17:03
 */
//@Component
@Slf4j
@DependsOn("applicationContextHelper")
public class TenantBatteryServerManager implements Refreshable, InitializingBean {

    //@Resource
    private BatteryGateway tenantBatteryServerGateway;

    /**
     *  tenantId => batteryConfig
     */
    protected static final Map<String, TenantBatteryServerEntity> TENANT_BATTERY_MAP = new ConcurrentHashMap<>();

    /**
     *  battery => tenant
     */
    protected static final Map<String, TenantBatteryServerEntity> BATTERY_APP_ID_TENANT_MAP = new ConcurrentHashMap<>();

    @Override
    public void refresh() {
        List<TenantBatteryServerEntity> allConfig = tenantBatteryServerGateway.getAllConfig();
        update(allConfig);
    }

    private synchronized void update(List<TenantBatteryServerEntity> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        TENANT_BATTERY_MAP.clear();
        BATTERY_APP_ID_TENANT_MAP.clear();
        for (TenantBatteryServerEntity tenantBatteryServerEntity : list) {
            TENANT_BATTERY_MAP.put(tenantBatteryServerEntity.getTenantId(), tenantBatteryServerEntity);
            BATTERY_APP_ID_TENANT_MAP.put(tenantBatteryServerEntity.getAppId(),tenantBatteryServerEntity);
        }
    }

    public synchronized void updateOne(TenantBatteryServerEntity one) {
        if (one == null) {
            return;
        }
        TENANT_BATTERY_MAP.put(one.getTenantId(), one);
        BATTERY_APP_ID_TENANT_MAP.put(one.getAppId(),one);
    }

    public synchronized TenantBatteryServerEntity getByTenantId(String tenantId){
        if(StringUtils.isEmpty(tenantId)){
            return null;
        }
        return TENANT_BATTERY_MAP.get(tenantId);
    }

    public synchronized TenantBatteryServerEntity getByAppId(String appId){
        if(StringUtils.isEmpty(appId)){
            return null;
        }
        return BATTERY_APP_ID_TENANT_MAP.get(appId);
    }


    @Override
    public void afterPropertiesSet() throws Exception {
        this.refresh();
    }
}
