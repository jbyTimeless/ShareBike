package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.TenantMultiServerCo;
import com.xyy.ebike.management.api.dto.TenantMultiServerCmd;
import com.xyy.ebike.management.api.dto.TenantMultiServerQry;

import java.util.List;

/**
 * <p>
 * 租户中台服务绑定关系 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-03-15
 */
public interface TenantMultiServerService {

    TenantMultiServerCo getAllConfigByTenantId(TenantMultiServerQry cmd);

    void create(TenantMultiServerCmd cmd);

    List<TenantMultiServerCo> getAllConfig();

}
