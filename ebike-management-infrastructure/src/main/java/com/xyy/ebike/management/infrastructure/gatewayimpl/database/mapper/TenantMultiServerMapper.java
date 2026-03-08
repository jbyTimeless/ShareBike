package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.TenantMultiServerDO;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 租户中台服务绑定关系 Mapper 接口
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-03-15
 */
public interface TenantMultiServerMapper extends BaseMapper<TenantMultiServerDO> {

    @Select("select tenant_id,customer_id,multi_server_api_secret, multi_server_api_key from t_tenant_multi_server")
    @InterceptorIgnore(tenantLine = "true")
    List<TenantMultiServerDO> getAllConfig();
}
