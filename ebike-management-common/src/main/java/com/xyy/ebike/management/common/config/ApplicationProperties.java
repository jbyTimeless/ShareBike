package com.xyy.ebike.management.common.config;

import com.xyy.ebike.management.common.appconfig.TenantDomainConfig;
import com.xyy.ebike.management.common.utils.NumberUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2022/8/31 16:52
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "xyy")
public class ApplicationProperties {

    private Map<String, String> tenantDisplayCarPercent;

    /**
     * map-service 配置
     */
    private MapServiceConfig mapServiceConfig;

    // 总部租户ID 1
    private String rootTenant;

    private TenantDomainConfig apiDomain;

    /**
     * 展示车辆百分比 [0,100]
     * 配合 角色权限
     *
     * @param tenantId
     * @return
     */
    public int getDisplayCarPercent(String tenantId) {
        if (StringUtils.isEmpty(tenantId)) {
            return 100;
        }
        if (tenantDisplayCarPercent == null || tenantDisplayCarPercent.isEmpty()) {
            return 100;
        }
        String percent = tenantDisplayCarPercent.get("tenant_" + tenantId);
        Integer percentVal = NumberUtils.parseInt(percent, null);
        if (percentVal == null || percentVal < 0 || percentVal > 100) {
            return 100;
        }
        return percentVal;
    }

    public boolean isRootTenant(String tenantId) {
        if (StringUtils.isEmpty(tenantId)) {
            return true;
        }
        if (StringUtils.equals(tenantId, rootTenant)) {
            return true;
        }
        return false;
    }

}
