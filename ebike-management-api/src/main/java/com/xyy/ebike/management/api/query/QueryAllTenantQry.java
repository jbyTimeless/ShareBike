package com.xyy.ebike.management.api.query;

import com.xyy.dto.Query;
import lombok.Data;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/20 23:51
 */
@Data
public class QueryAllTenantQry extends Query {

    private Boolean izFilterRootTenant;

}
