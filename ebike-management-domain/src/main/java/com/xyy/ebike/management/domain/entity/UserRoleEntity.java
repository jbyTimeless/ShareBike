package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 用户角色关联表
 *
 * @author wxd
 * @date 2021-11-09
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class UserRoleEntity extends BaseEntity {

        private Long id;

        /**
         * 用户ID
         */
        private Long userId;

        /**
         * 角色ID
         */
        private Long roleId;

}