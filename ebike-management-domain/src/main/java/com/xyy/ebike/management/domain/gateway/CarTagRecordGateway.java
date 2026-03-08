package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.CarTagRecordEntity;
import com.xyy.ebike.management.domain.entity.HasAllTypeRecordEntity;
import com.xyy.ebike.management.domain.entity.HasRecordEntity;
import com.xyy.ebike.management.domain.query.CarTagRecordDomainPageQuery;

import java.util.List;

/**
 * @author ljq
 */
public interface CarTagRecordGateway {

    /**
     * 根据条件分页查新车辆标签记录
     *
     * @param carTagRecordDomainPageQuery
     * @return
     */
    PageDTO<CarTagRecordEntity> page(CarTagRecordDomainPageQuery carTagRecordDomainPageQuery);

    /**
     * 判断是否有生成任务的记录
     *
     * @param ids
     * @return
     */
    Boolean izHaveCreateTask(List<Long> ids);

    /**
     * 根据id列表删除记录
     *
     * @param ids
     * @return
     */
    Integer carTagRecordDel(List<Long> ids);

    /**
     * 查询 carIds 中已存在 typeId 的carId列表
     *
     * @param serviceId
     * @param typeId
     * @param carIds
     * @return
     */
    List<String> haveRecordCarList(Long serviceId, Integer typeId, List<String> carIds);

    List<HasRecordEntity> haveRecordCarListByTypes(Long serviceId, List<Integer> typeId, List<String> carIds);


    /**
     * 添加车辆标签记录
     *
     * @param serviceId
     * @param areaId
     * @param typeId
     * @param carIds
     * @return
     */
    Integer carTagRecordAdd(Long serviceId, Long areaId, Integer typeId, List<String> carIds, List<String> imeis);

    /**
     * 添加车辆标签记录
     *
     * @param serviceId
     * @param areaId
     * @param list
     * @return
     */
    Integer carTagRecordAddList(Long serviceId, Long areaId, List<HasRecordEntity> list);

    /**
     * 判断是否存在该类型的标签记录
     *
     * @param typeId
     * @return
     */
    Boolean izHaveRecord(Integer typeId);

    /**
     * 根据 id 查询
     *
     * @param ids
     * @return
     */
    List<CarTagRecordEntity> recordListByIds(List<Long> ids);

    /**
     * 根据carIds 查询记录列表
     *
     * @param carIds
     * @return
     */
    List<CarTagRecordEntity> recordListByCarIds(List<String> carIds);

    /**
     * 根据carIds 查询记录列表
     * @param carIds
     * @return
     */
    List<CarTagRecordEntity> recordListByCarTypeIds(List<Integer> carTagTypeIds);

    /**
     * 根据carId删除标签
     *
     * @param carId
     * @return
     */
    Integer carTagRecordDel(String carId);

    /**
     * 同步车辆标签类型给consume
     *
     * @param carTagRecordEntities
     */
    void carTagKafkaAsync(List<String> carIds, List<CarTagRecordEntity> carTagRecordEntities, Long serviceId);

    /**
     * 根据taskId查询记录
     *
     * @param taskId
     * @param type
     * @return
     */
    CarTagRecordEntity getByTaskId(Long taskId, Integer type);

    /**
     * 更新记录
     *
     * @param carTagRecordEntity
     * @return
     */
    Integer updateCarTag(CarTagRecordEntity carTagRecordEntity);

    List<HasAllTypeRecordEntity> getHasAllTagRecord(Long serviceId, List<Integer> typeId, List<String> carIds);


    Integer carTagRecordDelBatch(Long serviceId, List<Integer> typeId, List<String> carIds);

    List<CarTagRecordEntity> getByCarId(Long serviceId, String carId);

    void carTagRecordAddOneCar(Long serviceId, Long maintainAreaId, List<Integer> typeIds, String carId, String imei);
}
