package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 服务区角色关联表
 *
 * @author wxd
 * @date 2021-11-09
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_service_role")
@Accessors(chain = true)
public class ServiceRoleDO extends BaseDO {

        private Long id;
        /**
         * 服务区ID
         */
        private Long serviceId;

        /**
         * 角色ID
         */
        private Long roleId;







}