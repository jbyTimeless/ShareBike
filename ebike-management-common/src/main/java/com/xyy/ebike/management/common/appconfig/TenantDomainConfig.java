package com.xyy.ebike.management.common.appconfig;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.util.Set;

/**
 * @Description
 * @Author HU WEI
 * Date 2022/7/4 18:31
 */
@Data
public class TenantDomainConfig {

    private String defaultClientDomain;

    private String defaultBusinessDomain;

    private TenantDomain prod;

    private TenantDomain prod2;

    private TenantDomain uat;

    /**
     * 查找顺序  prod -> prod2 -> uat -> default
     * @param tenantId
     * @return
     */
    public ApiDomain getApiDomain(String tenantId){
        if(StringUtils.isBlank(tenantId)){
            return null;
        }
        ApiDomain apiDomain = getApiDomain(tenantId, this.prod);
        if(apiDomain!=null){
            return apiDomain;
        }

        apiDomain = getApiDomain(tenantId,this.prod2);
        if(apiDomain!=null){
            return apiDomain;
        }

        apiDomain = getApiDomain(tenantId,this.uat);
        if(apiDomain!=null){
            return apiDomain;
        }

        return new ApiDomain(tenantId,defaultClientDomain,defaultBusinessDomain);
    }

    private ApiDomain getApiDomain(String tenantId,TenantDomain tenantDomain){
        if(tenantDomain==null){
            return null;
        }
        Set<String> tenantIds = tenantDomain.getTenantIds();
        if(tenantIds==null || tenantIds.isEmpty()){
            return null;
        }
        if(tenantIds.contains(tenantId)){
            return new ApiDomain(tenantId,tenantDomain.getClientDomain(),tenantDomain.getBusinessDomain());
        }
        return null;
    }
}
