package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.xyy.ebike.management.domain.entity.StorageComponentNoEntity;
import com.xyy.ebike.management.domain.entity.StorageRecordEntity;
import com.xyy.ebike.management.domain.query.RecordDomainQuery;
import com.xyy.ebike.management.infrastructure.config.mybatisplus.mapper.MyBaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.StorageRecordDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @Description 出入库记录信息mapper
 * @Author 余孛
 * @Date 2022/5/7 14:01
 */
@Mapper
public interface StorageRecordMapper extends MyBaseMapper<StorageRecordDO> {

    @Select({"<script>",
            "select count(sr.id)" +
                    "  from t_management_storage_record sr " +
                    "  inner join  t_management_storage_component_configuration scc on scc.id = sr.storage_component_id" +
                    "  left join t_management_user u1  on  sr.receiver = u1.pin and u1.iz_del = 0",
            "  left join t_management_user u2  on  sr.operator = u2.pin and u2.iz_del = 0",
            "  where sr.iz_del = 0  ",
            "<if test= 'componentName != null and componentName != \"\"'> and scc.component_name = #{componentName}  </if>",
            "<if test= 'operationType != null '> and sr.operation_type = #{operationType}  </if>",
            "<if test= 'startOperationTime != null '> and sr.operation_time >= #{startOperationTime}  </if>",
            "<if test= 'endOperationTime != null '> and #{endOperationTime} >= sr.operation_time  </if>",
            "<if test= 'keyWord != null and keyWord != \"\"'> and (u1.name like concat('%', #{keyWord}, '%')  " +
                    " or u1.phone like concat('%', #{keyWord}, '%')" +
                    " or u2.name like concat('%', #{keyWord}, '%') " +
                    " or u2.phone like concat('%', #{keyWord}, '%'))</if>",
            "</script>"})
    long count(RecordDomainQuery query);


    List<StorageRecordEntity> pageList(IPage<StorageRecordDO> page, @Param(value = "query") RecordDomainQuery query);

    @Select({"<script>",
            "select u.name" +
                    "  from t_management_storage_record sr " +
                    "  left join t_management_storage_record_detail srd  on  srd.record_id = sr.id and srd.iz_del = 0",
            "  left join t_management_user u  on  sr.receiver = u.pin and u.iz_del = 0",
            "  where sr.iz_del = 0  ",
            "<if test= 'componentNo != null and componentNo != \"\"'> and srd.component_no = #{componentNo} </if>",
            "  and sr.operation_type = 1 ",
            "order by sr.created_at desc",
            " limit 1 ",
            "</script>"})
    String queryReceiverByComponentNo(StorageComponentNoEntity entity);
}
