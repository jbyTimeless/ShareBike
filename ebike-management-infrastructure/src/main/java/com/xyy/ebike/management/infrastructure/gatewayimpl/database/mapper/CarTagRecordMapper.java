package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.xyy.ebike.management.infrastructure.config.mybatisplus.mapper.MyBaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarTagRecordDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.HasAllTypeRecord;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.HasRecord;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/5/23 17:06
 */
public interface CarTagRecordMapper extends MyBaseMapper<CarTagRecordDO> {

    @Select({"<script>",
            "SELECT type_id AS typeId, GROUP_CONCAT(car_id) AS carIds FROM (SELECT car_id, type_id FROM t_management_car_tag_record WHERE service_id = #{serviceId} " +
                    "AND car_id IN " +
                    "   <foreach item='item' index='index' collection='carIds' open='(' separator=',' close=')'>" +
                    "       #{item}" +
                    "   </foreach>" +
                    "AND type_id IN " +
                    "   <foreach item='item' index='index' collection='typeIds' open='(' separator=',' close=')'>" +
                    "       #{item}" +
                    "   </foreach>" +
                    "AND iz_cancel = 0 GROUP BY car_id, type_id) a GROUP BY type_id",
            "</script>"})
    List<HasRecord> haveRecordCarListByTypes(Long serviceId, List<String> carIds, List<Integer> typeIds);

    @Select({"<script>",
            "SELECT car_id AS carId FROM (SELECT car_id, type_id FROM t_management_car_tag_record WHERE service_id = #{serviceId} " +
                    "AND car_id IN " +
                    "   <foreach item='item' index='index' collection='carIds' open='(' separator=',' close=')'>" +
                    "       #{item}" +
                    "   </foreach>" +
                    "AND type_id IN " +
                    "   <foreach item='item' index='index' collection='typeIds' open='(' separator=',' close=')'>" +
                    "       #{item}" +
                    "   </foreach>" +
                    "AND iz_cancel = 0 GROUP BY car_id, type_id) a GROUP BY car_id HAVING count(*) >= #{size}",
            "</script>"})
    List<HasAllTypeRecord> havaRecordCarListByAllTypeIds(Long serviceId, List<String> carIds, List<Integer> typeIds, Integer size);

}
