package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.StorageComponentConfigurationEntity;
import com.xyy.ebike.management.domain.entity.StorageComponentEntity;

import java.util.List;

/**
 * @Description 配件配置信息Gateway
 * @Author 余孛
 * @Date 2022/5/5 11:00
 */
public interface StorageComponentConfigurationGateway {

    Boolean checkFenceId(Long fenceId);

    Integer save(StorageComponentConfigurationEntity storageComponentConfigurationEntity);

    void deleteStorageComponentCache(List<StorageComponentEntity> storageComponentList);

    PageDTO<StorageComponentConfigurationEntity> pageList(Integer pageNum, Integer pageSize, StorageComponentConfigurationEntity entity);

    void delete(Long id);

    List<String> queryAllComponentNameList(StorageComponentConfigurationEntity entity);

    List<StorageComponentConfigurationEntity> queryAllComponentNameMapList(StorageComponentConfigurationEntity entity);


    StorageComponentConfigurationEntity queryByComponentName(String componentName);

    void update(StorageComponentConfigurationEntity entity);

    List<StorageComponentConfigurationEntity> queryByComponentNameList(List<String> componentNameList);

    List<String> queryBrandList();

    StorageComponentConfigurationEntity queryById(Long storageComponentId);

    List<StorageComponentConfigurationEntity> queryByIdList(List<Long> storageComponentIdList);
}
