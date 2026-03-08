package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.GfenceUpgradeConfigEntity;

import java.util.List;

/**
 * @author ljq
 */
public interface GfenceUpgradeConfigGateway {

    List<GfenceUpgradeConfigEntity> getAllConfig();

    GfenceUpgradeConfigEntity getConfigById(Long id) ;

    /**
     * 根据serviceId获取配置信息
     * @return
     */
    GfenceUpgradeConfigEntity getConfigByServiceId(Long serviceId);

    /**
     * 根据serviceId获取配置信息
     * @return
     */
    GfenceUpgradeConfigEntity getByServiceId(Long serviceId);

    /**
     * 创建配置
     * @param entity
     * @return
     */
    GfenceUpgradeConfigEntity create(GfenceUpgradeConfigEntity entity);

    /**
     * 更新配置表
     * @param entity
     * @return
     */
    Boolean updateById(GfenceUpgradeConfigEntity entity);

    /**
     * 根据id删除配置
     * @param id
     */
    void delete(Long id);
}
