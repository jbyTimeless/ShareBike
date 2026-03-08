package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.DeviceUpgradeRecordEntity;
import com.xyy.ebike.management.domain.query.TenantIdImeiQuery;
import com.xyy.ebike.management.domain.query.TenantIdJobIdQuery;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/7 10:12
 */
public interface DeviceUpgradeRecordGateway {

    /**
     * 创建升级记录
     * @param entity
     * @return
     */
    Boolean create(DeviceUpgradeRecordEntity entity);

    /**
     * 批量插入
     * @param list
     * @return
     */
    Boolean create(List<DeviceUpgradeRecordEntity> list);

    /**
     * 根据 imei查询 升级未成功（未发送/未返回/发送失败） 记录
     * @param imei
     * @return
     */
    DeviceUpgradeRecordEntity getNoSucRecordsByImei(String imei);

    /**
     * 查询未升级 或未升级成功的记录
     * @return
     */
    List<DeviceUpgradeRecordEntity> getNoUpgradeRecordList();

    /**
     * 根据configId 查询未升级 或未升级成功的记录
     * @return
     */
    List<DeviceUpgradeRecordEntity> getNoUpgradeRecordListByConfigId(Long configId);

    /**
     * 获取未升级的imei
     * @return
     */
    List<String> getNotUpgradeImei();

    /**
     * 根据imei将状态更新为取消
     * @param imeiList
     */
    void updateStatusToCancelByImeiList(List<String> imeiList);


    String deviceUpgrade(String imei, String url, Integer crc, Long version);

    String deviceUpgrade(String imei, String url, Integer crc, Long version,String tenantId);

    /**
     * 更新设备记录
     * @param recordsEntity
     * @return
     */
    Boolean updateRecords(DeviceUpgradeRecordEntity recordsEntity);

    /**
     * 批量更新设备记录
     * @param recordsEntityList
     * @return
     */
    Boolean updateBatch(List<DeviceUpgradeRecordEntity> recordsEntityList);


    /**
     * 根据ids批量更新status
     * @param ids
     * @param status
     * @return
     */
    Boolean updateStatusBatch(List<Long> ids,Integer status);

    /**
     * 设置jobId和记录id的绑定关系
     * @return
     */
    void setJobIdBind(String jobId,Long id);

    void setJobIdBind(String jobId,Long id,String tenantId);

    /**
     * 根据jobId查询查询记录
     * @return
     */
    DeviceUpgradeRecordEntity getRecordByJobId(String jobId);

    /**
     * 升级记录分页列表
     * @param pageNum 当前页
     * @param pageSize 页面大小
     * @param configId 任务id
     * @return
     */
    PageDTO<DeviceUpgradeRecordEntity> getRecordPageList(Integer pageNum, Integer pageSize, Long configId);

    /**
     * 根据jobId查询升级记录
     * @param jobId
     * @return
     */
    DeviceUpgradeRecordEntity getRecordsByJobId(String jobId);

    List<DeviceUpgradeRecordEntity> getNoSucRecordsByImeiTenantId(List<TenantIdImeiQuery> tenantIdImeiQueries);

    void updateRecordsByIdIgnoreTenantId(List<DeviceUpgradeRecordEntity> updateRecords);

    List<DeviceUpgradeRecordEntity> getRecordsByJobIdTenantId(List<TenantIdJobIdQuery> tenantIdImeiQueries);
}
