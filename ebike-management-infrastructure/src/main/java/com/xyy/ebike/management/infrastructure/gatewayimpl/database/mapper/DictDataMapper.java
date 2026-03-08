package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.DictDataDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 字典数据表 Mapper 接口
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-26
 */
@Mapper
public interface DictDataMapper extends BaseMapper<DictDataDO> {

    @Select("select id, tenant_id,sort,label,value,type,status,remark,created_at,created_pin,updated_at,updated_pin,version,iz_del " +
            "from t_management_dict_data where tenant_id=#{tenantId} and status=1 and type=#{type} ORDER BY sort ASC")
    @InterceptorIgnore(tenantLine = "true")
    List<DictDataDO> getCommonConfig(@Param("tenantId") String tenantId,@Param("type") String type);
}
