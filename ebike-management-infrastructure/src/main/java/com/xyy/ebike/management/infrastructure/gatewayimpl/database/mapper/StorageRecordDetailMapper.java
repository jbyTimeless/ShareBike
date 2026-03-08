package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.xyy.ebike.management.domain.entity.StorageRecordDetailEntity;
import com.xyy.ebike.management.domain.query.RecordDetailDomainQuery;
import com.xyy.ebike.management.infrastructure.config.mybatisplus.mapper.MyBaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.StorageRecordDetailDO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @Description 出入库记录信息明细mapper
 * @Author 余孛
 * @Date 2022/5/7 14:02
 */
public interface StorageRecordDetailMapper extends MyBaseMapper<StorageRecordDetailDO> {

    @Select({"<script>",
            "select count(srd.id)" +
                    "  from t_management_storage_record_detail srd " +
                    "  inner join  t_management_storage_record sr on  sr.id = srd.record_id and sr.iz_del = 0 " +
                    "  left join t_management_user u  on  sr.receiver = u.pin and u.iz_del = 0",
            "  where srd.iz_del = 0  ",
            "   and srd.record_id = #{recordId} ",
            "</script>"})
    long count(RecordDetailDomainQuery query);


    List<StorageRecordDetailEntity> pageList(IPage<StorageRecordDetailDO> page, @Param(value = "query") RecordDetailDomainQuery query);
}
