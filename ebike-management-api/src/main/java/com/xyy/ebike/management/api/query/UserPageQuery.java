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
public class UserPageQuery extends PageQuery {

    /**
     * 用户名
     */
    private String name;

    private String phone;

    private String profession;

    /**
     * 角色状态（1正常 0停用）
     */
    private Boolean status;

    private Long[] roleIds;

    private String start;

    private String end;

    private Long serviceId;

    private String nameOrPhone;

    private String subTenantId;
}
