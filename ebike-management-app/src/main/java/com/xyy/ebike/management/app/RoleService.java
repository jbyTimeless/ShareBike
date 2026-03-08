package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.RoleCO;
import com.xyy.ebike.management.api.clientobject.RoleManagementCO;
import com.xyy.ebike.management.api.dto.BaseCmd;
import com.xyy.ebike.management.api.dto.RoleBatchUpdateCmd;
import com.xyy.ebike.management.api.dto.RoleCmd;
import com.xyy.ebike.management.api.query.RolePageQuery;

import java.util.List;

/**
 * <p>
 * 角色表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
public interface RoleService {

    Boolean create(RoleCmd cmd);

    Boolean update(RoleCmd cmd);

    Integer delete(Long id);

    PageDTO<RoleCO> getPageList(RolePageQuery query);

    RoleCO select(Long id);

    Integer batchUpdate(RoleBatchUpdateCmd cmd);

    List<RoleCO> list(RoleCmd cmd);

    /**
     * 禁用启用
     * @param cmd
     * @return
     */
    Boolean disableEnabled(RoleCmd cmd);

    List<RoleCO> appList(RoleCmd cmd);

    List<RoleManagementCO> management(RoleCmd cmd);

    RoleCO getRootRole(BaseCmd cmd);
}
