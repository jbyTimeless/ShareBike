package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.xyy.ebike.management.domain.query.TenantIdImeiQuery;
import com.xyy.ebike.management.infrastructure.config.mybatisplus.mapper.MyBaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.VoiceUpgradeRecordDO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Set;

/**
 * <p>
 * 语音升级记录表 Mapper 接口
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-09
 */
public interface VoiceUpgradeRecordMapper extends MyBaseMapper<VoiceUpgradeRecordDO> {

    @InterceptorIgnore(tenantLine = "true")
    @Select({"<script> select id,tenant_id,imei,send_cmd_status,status,config_id,type,job_id,created_at,created_pin,updated_at,updated_pin,version,iz_del " +
            " from t_management_voice_upgrade_records where status in (0,2) and ( " +
            " <foreach collection=\"list\" item=\"item\" separator=\" or \"> \n" +
            "      (tenant_id = #{item.tenantId} and imei = #{item.imei})  " +
            "    </foreach> ) \n" +
            "</script>"})
    List<VoiceUpgradeRecordDO> getNoSucRecordsByImeiTenantId(List<TenantIdImeiQuery> tenantIdImeiQueries);

    @InterceptorIgnore(tenantLine = "true")
    @Select({"<script> select id,tenant_id,imei,send_cmd_status,status,config_id,type,job_id,created_at,created_pin,updated_at,updated_pin,version,iz_del " +
            " from t_management_voice_upgrade_records where id in (" +
            " <foreach collection=\"keySet\" item=\"item\" separator=\" , \"> \n" +
            " #{item} " +
            "    </foreach> \n" +
            ")" +
            " </script>"})
    List<VoiceUpgradeRecordDO> selectByIdsIgnoreTenantId(Set<Long> keySet);

    @Override
    @InterceptorIgnore(tenantLine = "true")
    Integer updateBatch(@Param("list") List<VoiceUpgradeRecordDO> list);
}
