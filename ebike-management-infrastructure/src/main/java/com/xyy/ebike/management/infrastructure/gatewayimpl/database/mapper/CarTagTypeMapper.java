package com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper;

import com.alibaba.fastjson.JSONObject;
import com.xyy.ebike.management.infrastructure.config.mybatisplus.mapper.MyBaseMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarTagTypeDO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 车辆标签类型 mapper 接口
 * @author ljq
 */
public interface CarTagTypeMapper extends MyBaseMapper<CarTagTypeDO> {


    /**
     * 查询服务区下最大的 type_id 和 sort
     *
     * @return
     */
    @Select("select max(type_id) as maxTypeId from t_management_car_tag_type")
    JSONObject getMaxSortAndTypeId();

    /**
     * 查询租户下所有标签类型，包括已删除的标签类型
     *
     * @param tenantId
     * @return
     */
    @Select("select id,type_id,tenant_id,name,sort,iz_del,iz_enable from t_management_car_tag_type where tenant_id = #{tenantId} order by updated_at desc")
    List<CarTagTypeDO> getAllCarTagType(@Param("tenantId") String tenantId);

    /**
     * 根据typeIds查询，包括已删除的标签类型
     * @param typeIds
     * @return
     */
    @Select({"<script>" +
            "select id,type_id,tenant_id,name,sort,iz_del,iz_enable from t_management_car_tag_type where " +
            "type_id in " +
            "<foreach collection='typeIds' item='typeId' index='index' open='(' separator=',' close=')'>#{typeId}</foreach>" +
            "</script>"})
    List<CarTagTypeDO> carTagTypeListByTypeIdsHaveDel(List<Integer> typeIds);

}
