package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.DeviceEntity;

import java.util.List;

/**
 * @author wxd
 * @date 2021-11-18 15:01
 */
public interface DeviceGateway {
    Boolean saveOrUpdate(DeviceEntity entity);

    /**
     * 根据版本获取imei list
     *
     * @param dVersion
     * @return
     */
    List<String> getImeiBydVersion(Long dVersion);

    /**
     * 获取imei list
     *
     * @return
     */
    List<String> getImeiList();

    /**
     * 根据版本和serviceId获取imei list
     *
     * @param dVersion
     * @return
     */
    List<String> getImeiBydVersionAndServiceId(Long dVersion, Long serviceId);

    /**
     * 根据serviceId获取imei list
     *
     * @param serviceId
     * @return
     */
    List<String> getImeiBydServiceId(Long serviceId);

    /**
     * 所有版本号的imei的数量
     *
     * @return
     */
    List<DeviceEntity> countImeiVersion();

    /**
     * 根据version获取升级列表
     *
     * @param version
     * @return
     */
    List<DeviceEntity> getImeiListByVersion(Long version);

    Boolean deviceBindHelmet(String imei, String helmet);

    Boolean deviceUnbindHelmet(String imei, String helmet);

    /**
     * 批量保存或设置
     * @param collect
     * @return
     */
    Boolean saveOrUpdateBatch(List<DeviceEntity> collect);
}
