package com.xyy.ebike.management.domain.gateway.refresh;

import com.xyy.ebike.management.domain.entity.TenantMultiServerEntity;
import com.xyy.ebike.management.domain.gateway.TenantMultiServerGateway;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/3/16 9:44
 */
@Component
@Slf4j
@DependsOn("applicationContextHelper")
public class TenantMultiServerManager implements Refreshable, InitializingBean {

    @Resource
    private TenantMultiServerGateway tenantMultiServerGateway;

    //key=tenantId
    protected static final Map<String, TenantMultiServerEntity> tenantMultiMap = new ConcurrentHashMap<>();

    @Override
    public void refresh() {
        try {
            List<TenantMultiServerEntity> list = tenantMultiServerGateway.getAllConfig();
            update(list);
        }catch (Exception e){
            log.error("刷新异常 TenantMultiServerManager",e);
        }
    }

    private synchronized void update(List<TenantMultiServerEntity> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        tenantMultiMap.clear();
        for (TenantMultiServerEntity tenantMultiServerEntity : list) {
            tenantMultiMap.put(tenantMultiServerEntity.getTenantId(), tenantMultiServerEntity);
        }
    }

    public synchronized TenantMultiServerEntity getTenantMulti(String tenantId){
        if(StringUtils.isEmpty(tenantId)){
            return null;
        }
        return tenantMultiMap.get(tenantId);
    }

    public synchronized Map<String, TenantMultiServerEntity> getAllTenantMulti(){
        return tenantMultiMap;
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        this.refresh();
    }
}
