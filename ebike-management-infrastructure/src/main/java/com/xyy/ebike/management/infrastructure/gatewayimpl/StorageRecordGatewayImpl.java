package com.xyy.ebike.management.infrastructure.gatewayimpl;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.common.enums.ComponentClassifyEnum;
import com.xyy.ebike.management.common.enums.OperationTypeEnum;
import com.xyy.ebike.management.domain.entity.StorageComponentConfigurationEntity;
import com.xyy.ebike.management.domain.entity.StorageRecordEntity;
import com.xyy.ebike.management.domain.gateway.StorageComponentConfigurationGateway;
import com.xyy.ebike.management.domain.gateway.StorageRecordGateway;
import com.xyy.ebike.management.domain.query.RecordDomainQuery;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.StorageRecordDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.StorageRecordMapper;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @Description 出入库记录gateway实现
 * @Author 余孛
 * @Date 2022/5/7 13:40
 */
@Service
public class StorageRecordGatewayImpl implements StorageRecordGateway {

    @Autowired
    private StorageRecordMapper storageRecordMapper;

    @Autowired
    private StorageComponentConfigurationGateway storageComponentConfigurationGateway;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(StorageRecordEntity storageRecordEntity) {
        StorageRecordDO storageRecordDO = ConvertorHelper.copyProperties(storageRecordEntity, StorageRecordDO.class);
        storageRecordMapper.insert(storageRecordDO);
        return storageRecordDO.getId();
    }

    @Override
    public PageDTO<StorageRecordEntity> pageList(RecordDomainQuery query) {
        long count = storageRecordMapper.count(query);
        PageDTO<StorageRecordEntity> pageDTO = new PageDTO<>();
        pageDTO.setPageNum(query.getPageNum());
        pageDTO.setPageSize(query.getPageSize());
        pageDTO.setCount(count);
        pageDTO.setOrders(query.getOrders());
        List<StorageRecordEntity> list = storageRecordMapper.pageList(new Page<>(query.getPageNum(), query.getPageSize()), query);
        if (CollectionUtils.isEmpty(list)){
            pageDTO.setList(Lists.newArrayList());
            return pageDTO;
        }
        List<Long> storageComponentIdList = list.stream().map(StorageRecordEntity::getStorageComponentId).collect(Collectors.toList());
        Map<Long, StorageComponentConfigurationEntity> map = Maps.newHashMap();
        if (CollectionUtils.isNotEmpty(storageComponentIdList)){
            List<StorageComponentConfigurationEntity> configurationEntityList = storageComponentConfigurationGateway.queryByIdList(storageComponentIdList);
            map = configurationEntityList.stream().collect(Collectors.toMap(StorageComponentConfigurationEntity::getId, t -> t, (t1, t2) -> t1));
        }
        Map<Long, StorageComponentConfigurationEntity> finalMap = map;
        list.forEach(storageRecordEntity -> {
            storageRecordEntity.setComponentClassifyName(ComponentClassifyEnum.getMsg(storageRecordEntity.getComponentClassify()));
            storageRecordEntity.setOperationTypeName(OperationTypeEnum.getMsg(storageRecordEntity.getOperationType()));
            if (null != storageRecordEntity.getStorageComponentId() && !finalMap.isEmpty()  && null != finalMap.get(storageRecordEntity.getStorageComponentId())){
                storageRecordEntity.setExistCode(finalMap.get(storageRecordEntity.getStorageComponentId()).getExistCode());
            }
        });
        pageDTO.setList(list);
        return pageDTO;
    }

}
