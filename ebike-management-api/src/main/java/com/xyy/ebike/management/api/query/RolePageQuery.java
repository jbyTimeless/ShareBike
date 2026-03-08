package com.xyy.ebike.management.api.query;

import com.xyy.dto.PageQuery;


import lombok.Data;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName UserPageQuery.java
 * @Description
 * @createTime 2021年11月02日 11:53:00
 */
@Data
public class RolePageQuery extends PageQuery {

    /**
     * 代理商id
     */
    private String subTenantId;

    /**
     * 角色状态（1正常 0停用）
     */
    private Boolean status;

    private String name;
}
