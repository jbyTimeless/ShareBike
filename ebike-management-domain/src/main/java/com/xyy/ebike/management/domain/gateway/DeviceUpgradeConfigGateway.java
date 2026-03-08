package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.DeviceUpgradeConfigEntity;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/7 10:10
 */
public interface DeviceUpgradeConfigGateway {

    /**
     * 新建设备升级任务
     * @param entity
     * @return
     */
    DeviceUpgradeConfigEntity creat(DeviceUpgradeConfigEntity entity);

    /**
     * 根据id 查询设备升级配置表
     * @param configId
     * @return
     */
    DeviceUpgradeConfigEntity getConfigById(Long configId);

    /**
     * 获取分页列表
     * @param pageNum
     * @param pageSiz
     * @return
     */
    PageDTO<DeviceUpgradeConfigEntity> getPageList(Integer pageNum, Integer pageSiz);

    /**
     * 根据 id列表 查询 设备配置列表
     * @param configIds
     * @return
     */
    List<DeviceUpgradeConfigEntity> getConfigList(List<Long> configIds);

    /**
     * 修改升级事务开关
     * @return
     */
    Boolean stopOrRecoverUpgrade(Long id);

    List<DeviceUpgradeConfigEntity> getConfigByIdListIgnoreTenantId(List<Long> configIdList);
}
