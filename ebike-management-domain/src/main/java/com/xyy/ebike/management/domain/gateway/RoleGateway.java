package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.RoleEntity;
import com.xyy.ebike.management.domain.entity.RoleManagementEntity;
import com.xyy.ebike.management.domain.query.RoleDomainPageQuery;

import java.util.List;
import java.util.Set;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName RoleGateway.java
 * @Description
 * @createTime 2021年11月02日 16:26:00
 */
public interface RoleGateway {
    Long create(RoleEntity entity);

    Boolean update(RoleEntity entity);

    Integer delete(Long id);

    PageDTO<RoleEntity> getPageList(RoleDomainPageQuery query);

    RoleEntity select(Long id);

    List<RoleEntity> list(RoleEntity copyProperties);

    Integer batchUpdate(List<Long> ids, Integer type);

    /**
     * 禁用启用
     * @return
     */
    Boolean disableEnabled(Long id);

    List<RoleEntity> appList(RoleEntity entity);

    List<RoleManagementEntity> management(RoleEntity entity);

    Set<String> selectRoleNameByUserId(Long id);

    RoleEntity getRootRole();

}
