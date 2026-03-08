package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.domain.entity.CarInfoEntity;
import com.xyy.ebike.management.domain.entity.CarOperationNumEntity;
import com.xyy.ebike.management.domain.entity.CarResultEntity;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 车辆管理
 *
 * @author wxd
 * @date 2021-10-29 11:40
 */
public interface CarInfoGateway {
    /**
     * 批量导入新增
     *
     * @param list 车辆列表
     * @return 更新条数
     */
    Integer add(List<CarInfoEntity> list);

    /**
     * 批量导入修改
     *
     * @param list 车辆列表
     * @return 更新条数
     */
    Boolean update(List<CarInfoEntity> list);

    /**
     * 新增
     *
     * @param carInfoEntity 车辆
     * @return 更新条数
     */
    Integer add(CarInfoEntity carInfoEntity);

    /**
     * 快速生成
     *
     * @param num           生成条数
     * @param carInfoEntity 入参
     * @return 更新条数
     */
    Integer batch(int num, CarInfoEntity carInfoEntity);

    /**
     * 批量上架
     *
     * @param serviceId 服务区ID
     * @param list      数据列表
     * @return 更新条数
     */
    List<CarResultEntity> batchOnline(Long serviceId, List<CarInfoEntity> list, Double lng, Double lat);

    /**
     * 批量下架
     *
     * @param list 数据列表
     * @return 更新条数
     */
    List<CarResultEntity> batchOffline(List<CarInfoEntity> list, Double lng, Double lat);

    /**
     * 车辆绑定设备
     *
     * @param carInfoEntity
     * @return 更新条数
     */
    Integer bindImei(CarInfoEntity carInfoEntity);

    /**
     * 根据车辆号或 IMEI 或头盔号获取车辆绑定信息
     *
     * @param carInfoEntity
     * @return
     */
    CarInfoEntity getBind(CarInfoEntity carInfoEntity);

    /**
     * 车辆绑定头盔
     *
     * @param carInfoEntity
     * @return
     */
    Boolean bindHelmet(CarInfoEntity carInfoEntity);

    /**
     * 绑定电压方案
     *
     * @param voltagePlanId 电压方案ID
     * @param carIds        车辆编号列表
     * @return 更新条数
     */

    Integer bindVoltagePlan(Long voltagePlanId, String[] carIds);


    /**
     * 车辆列表
     *
     * @param pageQuery 分页参数
     * @return 出参
     */
    PageDTO<CarInfoEntity> page(PageQuery pageQuery);

    /**
     * 车辆列表
     *
     * @param carInfoEntity 入参
     * @return 出参
     */
    List<CarInfoEntity> list(CarInfoEntity carInfoEntity);

    /**
     * 车辆列表
     *
     * @param carInfoEntity 入参
     * @return 出参
     */
    List<CarInfoEntity> exportList(CarInfoEntity carInfoEntity);

    /**
     * 根据设备号获取车辆信息
     *
     * @param imei 设备号
     * @return
     */
    CarInfoEntity getByImei(String imei);

    List<String> getImeiByCarIdList(List<String> carIds);

    /**
     * 车辆解绑
     *
     * @param carInfoEntity 入参
     * @return 结果
     */
    Integer unbindImei(CarInfoEntity carInfoEntity);

    Boolean unbindHelmet(CarInfoEntity carInfoEntity);

    /**
     * 获取详情
     *
     * @param carInfoEntity 入参
     * @return
     */
    CarInfoEntity getCar(CarInfoEntity carInfoEntity);

    /**
     * 更具电池编号获取车辆信息
     * @param batterySn
     * @return
     */
    CarInfoEntity getCarByBatterySn(String batterySn);


    /**
     * 批量更新车辆缓存信息
     *
     * @param carIds
     * @return
     */
    boolean updateRedisDetail(String[] carIds);

    /**
     * 批量上架
     *
     * @param entity 入参
     * @return 成功结果
     */
    CarInfoEntity online(CarInfoEntity entity, Double lng, Double lat);

    /**
     * 批量上架
     *
     * @param entity 入参
     * @return 成功结果
     */
    CarInfoEntity offline(CarInfoEntity entity,Double lng,Double lat);

    /**
     * 校验车辆列表都在某一服务区
     * @param carIds
     * @param serviceId
     * @return
     */
    List<CarInfoEntity> checkCarListInServiceId(List<String> carIds,Long serviceId);


    /**
     * 获取上架车辆数
     *
     * @return
     */
    List<CarOperationNumEntity> getOnlineCarNum();

    boolean isExportExist(String key, long timeout);

    void delExportKey(String key);

    CarInfoEntity onlineCheck(String carId);

    CarInfoEntity offlineCheck(String carId);

    List<CarResultEntity> changeServerAndOnline(Long serviceId, List<String> carIds, String nodeUrl);

    Integer bindBatterySn(CarInfoEntity car);

    List<CarInfoEntity> listByCarIds(List<String> carIds);

    List<CarInfoEntity> listByImeis(List<String> imeis);

    void carBindPartKafka(String carId,String imei,Integer izBindHelmet);
    
    CarInfoEntity getCarById(String carId);

    Boolean createRadPacketCar(CarInfoEntity entity);
    Boolean updateExpirationTime(String carId, LocalDateTime expirationTime);
}
