package com.xyy.ebike.management.domain.gateway.refresh;

import com.xyy.ebike.management.domain.entity.SubAccountEntity;
import com.xyy.ebike.management.domain.gateway.SubAccountGateway;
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
public class SubAccountManager implements Refreshable, InitializingBean {

    @Resource
    private SubAccountGateway subAccountGateway;

    //key=tenantId
    protected static final Map<String, List<SubAccountEntity>> saasSubAccountMap = new ConcurrentHashMap<>();

    @Override
    public void refresh() {
        try {
            List<SubAccountEntity> list = subAccountGateway.all();
            update(list);
        } catch (Exception e) {
            log.error("刷新异常 子账户管理表", e);
        }
    }

    private synchronized void update(List<SubAccountEntity> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        saasSubAccountMap.clear();
        Set<String> tenantIdSet = list.stream().map(SubAccountEntity::getAgentId).collect(Collectors.toSet());
        for (String tenantId : tenantIdSet) {
            List<SubAccountEntity> tenantAccount = list.stream().filter(entity -> tenantId.equals(entity.getAgentId())).collect(Collectors.toList());
            saasSubAccountMap.put(tenantId, tenantAccount);
        }
    }

    public synchronized List<SubAccountEntity> getAccountList(String tenantId) {
        if (StringUtils.isEmpty(tenantId)) {
            return null;
        }
        return saasSubAccountMap.get(tenantId);
    }

    public synchronized Map<String, List<SubAccountEntity>> getAllAccount() {
        return saasSubAccountMap;
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        this.refresh();
    }
}
