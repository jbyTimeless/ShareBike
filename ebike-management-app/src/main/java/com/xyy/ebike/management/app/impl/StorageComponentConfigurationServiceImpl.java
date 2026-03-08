package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.StorageComponentConfigurationCO;
import com.xyy.ebike.management.api.clientobject.StorageComponentNameMapCO;
import com.xyy.ebike.management.api.clientobject.StorageComponentQuantityCO;
import com.xyy.ebike.management.api.dto.StorageComponentConfigurationDto;
import com.xyy.ebike.management.api.dto.StorageComponentNameDTO;
import com.xyy.ebike.management.api.query.StorageComponentConfigurationQuery;
import com.xyy.ebike.management.app.StorageComponentConfigurationService;
import com.xyy.ebike.management.domain.entity.StorageComponentConfigurationEntity;
import com.xyy.ebike.management.domain.gateway.StorageComponentConfigurationGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description 配件配置service实现
 * @Author 余孛
 * @Date 2022/5/5 10:23
 */
@Service
public class StorageComponentConfigurationServiceImpl implements StorageComponentConfigurationService {

    @Autowired
    private StorageComponentConfigurationGateway componentConfigurationGateway;

    @Override
    public Integer save(StorageComponentConfigurationDto storageComponentConfigurationDto) {
       return componentConfigurationGateway.save(ConvertorHelper.copyProperties(storageComponentConfigurationDto, StorageComponentConfigurationEntity.class));
    }

    @Override
    public PageDTO<StorageComponentConfigurationCO> pageList(StorageComponentConfigurationQuery query) {
        StorageComponentConfigurationEntity entity = ConvertorHelper.copyProperties(query, StorageComponentConfigurationEntity.class);
        PageDTO<StorageComponentConfigurationEntity> pageDTO =  componentConfigurationGateway.pageList(query.getPageNum(),query.getPageSize(),entity);
        return ConvertorHelper.convert(pageDTO,StorageComponentConfigurationCO.class);
    }

    @Override
    public void delete(Long id) {
        componentConfigurationGateway.delete(id);
    }

    @Override
    public List<String> queryAllComponentNameList(StorageComponentNameDTO storageComponentNameDTO) {
        StorageComponentConfigurationEntity entity = ConvertorHelper.copyProperties(storageComponentNameDTO, StorageComponentConfigurationEntity.class);
        return componentConfigurationGateway.queryAllComponentNameList(entity);
    }

    @Override
    public List<StorageComponentNameMapCO> queryAllComponentNameMapList(StorageComponentNameDTO storageComponentNameDTO) {
        StorageComponentConfigurationEntity entity = ConvertorHelper.copyProperties(storageComponentNameDTO, StorageComponentConfigurationEntity.class);
        List<StorageComponentConfigurationEntity> storageComponentConfigurationEntities = componentConfigurationGateway.queryAllComponentNameMapList(entity);
        return ConvertorHelper.convert(storageComponentConfigurationEntities, StorageComponentNameMapCO.class);
    }



    @Override
    public StorageComponentQuantityCO queryByComponentName(String componentName) {
        StorageComponentConfigurationEntity storageComponentConfigurationEntity = componentConfigurationGateway.queryByComponentName(componentName);
        return ConvertorHelper.copyProperties(storageComponentConfigurationEntity, StorageComponentQuantityCO.class);
    }

    @Override
    public List<String> queryBrandList() {
        return componentConfigurationGateway.queryBrandList();
    }
}
