package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.xyy.ebike.management.infrastructure.config.mybatisplus.mapper.MyBaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.DeviceUpgradeConfigDO;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 设备固件升级配置 Mapper 接口
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-07
 */
public interface DeviceUpgradeConfigMapper extends MyBaseMapper<DeviceUpgradeConfigDO> {

    @InterceptorIgnore(tenantLine = "true")
    @Select({"<script> select id,tenant_id,service_id,iz_upgrade_switch,original_version,target_version,crc,url,mode,created_at,created_pin,updated_at,updated_pin,version,iz_del " +
            " from t_management_device_upgrade_config where id in (" +
            " <foreach collection=\"list\" item=\"item\" separator=\" , \"> \n" +
            " #{item} " +
            "    </foreach> \n" +
            ")" +
            " </script>"})
    List<DeviceUpgradeConfigDO> getConfigByIdListIgnoreTenantId(List<Long> list);
}
