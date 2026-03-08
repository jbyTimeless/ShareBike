package com.xyy.ebike.management.api.query;

import com.xyy.dto.Query;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:46
 */
@Data
public class QueryTenantByDomainQry extends Query {

    @NotEmpty
    private String domain;
}
