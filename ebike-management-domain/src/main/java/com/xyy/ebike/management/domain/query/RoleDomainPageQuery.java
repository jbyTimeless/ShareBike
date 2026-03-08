package com.xyy.ebike.management.domain.query;

import com.xyy.dto.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName UserPageQuery.java
 * @Description
 * @createTime 2021年11月02日 11:53:00
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class RoleDomainPageQuery extends PageQuery {
    private String subTenantId;
    private Boolean status;
    private String name;
}
