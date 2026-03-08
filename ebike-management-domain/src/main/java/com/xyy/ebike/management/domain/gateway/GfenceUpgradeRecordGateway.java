package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.GfenceUpgradeRecordEntity;

import java.util.List;

/**
 * @author ljq
 */
public interface GfenceUpgradeRecordGateway {

    /**
     * 创建记录
     * @param entity
     * @return
     */
    Boolean create(GfenceUpgradeRecordEntity entity);
    /**
     * 更新围栏数据
     * @param imei
     * @param url
     * @param crc
     * @param izFenceEnable
     * @return
     */
    String upgradeFence(String imei,String url,Integer crc,Boolean izFenceEnable);

    /**
     * 更新内置围栏使能
     * @param imei
     * @param izFenceEnable
     * @return
     */
    String upgradeFenceEnable(String imei,Boolean izFenceEnable);

    Boolean updateById(GfenceUpgradeRecordEntity recordEntity);

    Boolean insertBatch(List<GfenceUpgradeRecordEntity> recordEntityList);

    GfenceUpgradeRecordEntity getRecordByJobId(String jobId);

    GfenceUpgradeRecordEntity getNoSucRecordByImei(String imei);

}
