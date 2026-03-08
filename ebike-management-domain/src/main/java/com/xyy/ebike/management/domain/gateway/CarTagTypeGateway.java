package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.CarTagTypeEntity;

import java.util.List;

/**
 * 车辆标签 gateway
 * @author ljq
 */
public interface CarTagTypeGateway {
    /**
     * 查询租户全部车辆标签类型
     * @return
     */
    List<CarTagTypeEntity> carTagTypeList(List<Integer> typeIds, Boolean izEnable);

    /**
     * 根据标签名称查询标签
     * @param name
     * @return
     */
    CarTagTypeEntity getTagTypeByName(String name);

    /**
     * 根据TypeIds
     * @param typeIds
     * @return
     */
    List<CarTagTypeEntity> carTagTypeListByTypeIds(List<Integer> typeIds);


    /**
     * 根据TypeIds 包含已删除
     * @param typeIds
     * @return
     */
    List<CarTagTypeEntity> carTagTypeListByTypeIdsHaveDel(List<Integer> typeIds);

    /**
     * 添加车辆标签类型
     * @param tagName
     * @param izEnable
     */
    void addCarTagType(String tagName,Boolean izEnable);

    /**
     * 车辆标签类型排序
     * @param carTagTypeEntityList
     */
    void carTagTypeSort(List<CarTagTypeEntity> carTagTypeEntityList);

    /**
     * 根据id删除车辆标签类型
     * @param id
     */
    void deleteById(Integer id);

    /**
     * 根据typeId 删除车辆标签类型
     * @param typeId
     */
    void deleteByTypeId(Integer typeId);

    /**
     * 车辆标签类型数量
     * @return
     */
    Long serviceCarTagTypeCount();

    /**
     * 查询所有标签类型，包括已删除标签类型
     * @return
     */
    List<CarTagTypeEntity> allCarTagType();

    /**
     * 批量启用禁用
     * @param typeIds
     * @param izEnable
     */
    void batchEnable(List<Integer> typeIds, Boolean izEnable);

    Integer deleteByTypeIdBatch(List<Integer> typeIds);

    /**
     * 更新
     * @param carTagTypeEntity
     */
    void update(CarTagTypeEntity carTagTypeEntity);

    PageDTO<CarTagTypeEntity> carTagTypePage(int pageNum, int pageSize);

    CarTagTypeEntity getByTypeId(Integer typeId);

    List<Integer> checkEnableTags(List<Integer> typeIds);
}
