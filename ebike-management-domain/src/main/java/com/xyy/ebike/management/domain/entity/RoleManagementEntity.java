package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 角色表
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class RoleManagementEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;
    /**
     * 角色名称
     */
    private String name;

    private Long userCount;
}
