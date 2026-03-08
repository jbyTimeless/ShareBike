package com.xyy.ebike.management.api.clientobject;



import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * 员工管理
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
@Data
public class RoleManagementCO{

    private static final long serialVersionUID = 1L;


    /**
     * 角色名称
     */
    private String name;

    /**
     * 角色成员数量
     */
    private Long userCount;

}
