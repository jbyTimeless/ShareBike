package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.xyy.ebike.management.domain.entity.StorageBatteryEntity;
import com.xyy.ebike.management.domain.entity.StorageComponentAppEntity;
import com.xyy.ebike.management.domain.entity.StorageComponentEntity;
import com.xyy.ebike.management.domain.entity.StorageComponentNoEntity;
import com.xyy.ebike.management.infrastructure.config.mybatisplus.mapper.MyBaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.StorageComponentDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @Description 配件信息mapper
 * @Author 余孛
 * @Date 2022/5/6 15:25
 */
@Mapper
public interface StorageComponentMapper extends MyBaseMapper<StorageComponentDO> {

    @Select({"<script>",
            "select scc.component_name as componentName, scc.component_classify as componentClassify, scc.brand, sc.component_no as componentNo" +
                    "  from t_management_storage_component_configuration scc " +
                    "left join t_management_storage_batch sb on scc.id=sb.storage_component_id and sb.iz_del = 0 " +
                    "left join t_management_storage_component sc on sb.id=sc.batch_id and sc.iz_del = 0",
            " where scc.iz_del = 0 ",
            "<if test= 'componentNo != null and componentNo != \"\"'> and sc.component_no = #{componentNo} </if>",
            "<if test= 'operationType != null'> and sc.stock_state = #{operationType} </if>",
            "order by sc.created_at desc",
            " limit 1 ",
            "</script>"})
    StorageComponentAppEntity selectByComponentNo(StorageComponentNoEntity entity);

    @Select({"<script>",
            "select sc.id, sc.tenant_id as tenantId,sc.component_no as componentNo, sc.batch_id as batchId ,sc.batch_no as batchNo," +
                    "sc.stock_state as stockState,sc.cycle_times as cycleTimes,sc.warehousing_time as warehousingTime," +
                    "sc.created_at as createdAt,sc.created_pin as createdPin,sc.updated_at as updatedAt," +
                    "sc.updated_pin as updatedPin,sc.version," +
                    "sc.iz_del as izDel,scc.component_name as componentName" +
                    "  from t_management_storage_component sc " +
                    "  left join t_management_storage_batch sb  on  sc.batch_id = sb.id and sb.iz_del = 0" +
                    "  inner join t_management_storage_component_configuration scc on sb.storage_component_id = scc.id and scc.iz_del = 0",
            "  where sc.iz_del = 0 and sc.component_no in  ",
            "<foreach item=\"item\" index=\"index\" collection=\"componentNoList\"\n" +
                    "        open=\"(\" separator=\",\" close=\")\" nullable=\"true\"> #{item} </foreach>",
            "order by sc.created_at desc",
            "</script>"})
    List<StorageComponentEntity> selectByComponentNoList(List<String> componentNoList);

    List<Long> selectByComponentName(@Param(value = "componentName") String componentName);

    @Select("select tsc.config_id, tsc.component_no,tscc.iz_bms,tscc.voltage_plan_id from t_management_storage_component tsc,t_management_storage_component_configuration tscc where tsc.config_id = tscc.id  and component_no = #{componentNo}")
    StorageBatteryEntity info(@Param(value = "componentNo") String componentNo);
}
