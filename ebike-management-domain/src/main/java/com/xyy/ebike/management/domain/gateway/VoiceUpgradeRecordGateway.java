package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.VoiceUpgradeRecordEntity;
import com.xyy.ebike.management.domain.query.TenantIdImeiQuery;
import com.xyy.ebike.management.domain.query.TenantIdJobIdQuery;

import java.util.List;

/**
 * @author ljq
 */
public interface VoiceUpgradeRecordGateway {

    VoiceUpgradeRecordEntity getNoSucRecordsByImei(String imei);

    String voiceUpgrade(String imei, String url, String indexList, Integer type, Integer crc);

    String voiceUpgrade(String imei, String url, String indexList, Integer type, Integer crc,String tenantId);

    Boolean updateRecords(VoiceUpgradeRecordEntity recordsEntity);

    Boolean updateBatch(List<VoiceUpgradeRecordEntity> recordsEntityList);

    VoiceUpgradeRecordEntity getRecordsByJobId(String jobId);

    /**
     * 设置jobId和记录id的绑定关系
     * @return
     */
    void setJobIdBind(String jobId,Long id);

    void setJobIdBind(String jobId, Long id,String tenantId);

    /**
     * 根据jobId查询查询记录
     * @return
     */
    VoiceUpgradeRecordEntity getRecordByJobId(String jobId);


    List<VoiceUpgradeRecordEntity> getNoUpgradeRecordList();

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

    /**
     * 创建升级记录
     * @param entity
     * @return
     */
    Boolean create(VoiceUpgradeRecordEntity entity);

    Boolean create(List<VoiceUpgradeRecordEntity> list);

    /**
     * 获取imei list
     * @return
     */
    List<String> getImeiList();

    /**
     * 分页列表
     * @param configId
     * @return
     */
    PageDTO<VoiceUpgradeRecordEntity> pageList(Integer pageNum, Integer pageSize, Long configId);

    /**
     * 根据configId 查询未升级 或未升级成功的记录
     * @return
     */
    List<VoiceUpgradeRecordEntity> getNoUpgradeRecordListByConfigId(Long configId);

    List<VoiceUpgradeRecordEntity> getNoSucRecordsByImeiTenantId(List<TenantIdImeiQuery> tenantIdImeiQueries);

    List<VoiceUpgradeRecordEntity> getRecordsByJobIdTenantId(List<TenantIdJobIdQuery> tenantIdImeiQueries);

    void updateRecordsByIdIgnoreTenantId(List<VoiceUpgradeRecordEntity> collect);
}
