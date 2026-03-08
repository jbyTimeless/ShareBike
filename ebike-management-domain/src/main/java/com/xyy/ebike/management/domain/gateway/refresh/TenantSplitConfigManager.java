package com.xyy.ebike.management.domain.gateway.refresh;

import com.xyy.ebike.management.domain.entity.AccountEntity;
import com.xyy.ebike.management.domain.gateway.AccountGateway;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/3/16 9:44
 */
@Component
@Slf4j
@DependsOn("applicationContextHelper")
public class TenantSplitConfigManager implements Refreshable, InitializingBean {

    @Resource
    private AccountGateway accountGateway;

    //key=tenantId
    protected static final Map<String, List<AccountEntity>> saasAccountMap = new ConcurrentHashMap<>();

    @Override
    public void refresh() {
        try {
            List<AccountEntity> list = accountGateway.all();
            update(list);
        } catch (Exception e) {
            log.error("刷新异常 分账账户信息", e);
        }
    }

    private synchronized void update(List<AccountEntity> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        saasAccountMap.clear();
        Set<String> tenantIdSet = list.stream().map(AccountEntity::getAgentId).collect(Collectors.toSet());
        for (String tenantId : tenantIdSet) {
            List<AccountEntity> tenantAccount = list.stream().filter(entity -> tenantId.equals(entity.getAgentId())).collect(Collectors.toList());
            saasAccountMap.put(tenantId, tenantAccount);
        }
    }

    public synchronized List<AccountEntity> getAccountList(String tenantId) {
        if (StringUtils.isEmpty(tenantId)) {
            return null;
        }
        return saasAccountMap.get(tenantId);
    }

    public synchronized Map<String, List<AccountEntity>> getAllAccount() {
        return saasAccountMap;
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        this.refresh();
    }
}
