package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.VoiceUpgradeConfigDO;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 语音升级配置表 Mapper 接口
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-09
 */
public interface VoiceUpgradeConfigMapper extends BaseMapper<VoiceUpgradeConfigDO> {

    @InterceptorIgnore(tenantLine = "true")
    @Select({"<script> select id,tenant_id,service_id,index_list,iz_upgrade_switch,type,crc,url,mode,created_at,created_pin,updated_at,updated_pin,version,iz_del " +
            " from t_management_voice_upgrade_configs where id in (" +
            " <foreach collection=\"list\" item=\"item\" separator=\" , \"> \n" +
            " #{item} " +
            "    </foreach> \n" +
            ")" +
            " </script>"})
    List<VoiceUpgradeConfigDO> getConfigByIdListIgnoreTenantId(List<Long> configIdList);
}
