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
public class UserDomainPageQuery extends PageQuery {
    private String name;

    private String phone;

    private String profession;

    private Boolean status;

    private Long[] roleIds;

    private String start;

    private String end;

    private Long serviceId;

    private String nameOrPhone;

    private String subTenantId;
}
