package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.StorageComponentConfigurationCO;
import com.xyy.ebike.management.api.clientobject.StorageComponentNameMapCO;
import com.xyy.ebike.management.api.clientobject.StorageComponentQuantityCO;
import com.xyy.ebike.management.api.dto.StorageComponentConfigurationDto;
import com.xyy.ebike.management.api.dto.StorageComponentNameDTO;
import com.xyy.ebike.management.api.query.StorageComponentConfigurationQuery;

import java.util.List;

/**
 * @Description 配件配置service
 * @Author 余孛
 * @Date 2022/5/5 10:21
 */
public interface StorageComponentConfigurationService {
    Integer save(StorageComponentConfigurationDto storageComponentConfigurationDto);

    PageDTO<StorageComponentConfigurationCO> pageList(StorageComponentConfigurationQuery query);

    void delete(Long id);

    List<String> queryAllComponentNameList(StorageComponentNameDTO storageComponentNameDTO);

    List<StorageComponentNameMapCO> queryAllComponentNameMapList(StorageComponentNameDTO storageComponentNameDTO);


    StorageComponentQuantityCO queryByComponentName(String componentName);

    List<String> queryBrandList();
}
