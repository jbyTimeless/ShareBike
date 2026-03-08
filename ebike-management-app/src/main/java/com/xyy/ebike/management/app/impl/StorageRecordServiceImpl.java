package com.xyy.ebike.management.app.impl;

import com.alibaba.fastjson.JSON;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.StorageRecordCO;
import com.xyy.ebike.management.api.clientobject.StorageRecordDetailCO;
import com.xyy.ebike.management.api.dto.StorageRecordDetailDTO;
import com.xyy.ebike.management.api.dto.StorageRecordWithCodeDto;
import com.xyy.ebike.management.api.dto.StorageRecordWithOuCodeDto;
import com.xyy.ebike.management.api.query.StorageRecordDetailQuery;
import com.xyy.ebike.management.api.query.StorageRecordQuery;
import com.xyy.ebike.management.app.StorageRecordService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.enums.OperationTypeEnum;
import com.xyy.ebike.management.common.enums.StockStateEnum;
import com.xyy.ebike.management.domain.entity.StorageComponentConfigurationEntity;
import com.xyy.ebike.management.domain.entity.StorageComponentEntity;
import com.xyy.ebike.management.domain.entity.StorageRecordDetailEntity;
import com.xyy.ebike.management.domain.entity.StorageRecordEntity;
import com.xyy.ebike.management.domain.gateway.StorageComponentConfigurationGateway;
import com.xyy.ebike.management.domain.gateway.StorageComponentGateway;
import com.xyy.ebike.management.domain.gateway.StorageRecordDetailGateway;
import com.xyy.ebike.management.domain.gateway.StorageRecordGateway;
import com.xyy.ebike.management.domain.query.RecordDetailDomainQuery;
import com.xyy.ebike.management.domain.query.RecordDomainQuery;
import com.xyy.exception.BizException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @Description 出入库记录service实现
 * @Author 余孛
 * @Date 2022/5/5 10:22
 */
@Service
@Slf4j
public class StorageRecordServiceImpl implements StorageRecordService {

    @Autowired
    private StorageRecordGateway storageRecordGateway;

    @Autowired
    private StorageRecordDetailGateway storageRecordDetailGateway;

    @Autowired
    private StorageComponentConfigurationGateway storageComponentConfigurationGateway;

    @Autowired
    private StorageComponentGateway storageComponentGateway;

    @Override
    public Integer operateWithOutCode(StorageRecordWithOuCodeDto dto) {
        StorageComponentConfigurationEntity storageComponentConfigurationEntity = storageComponentConfigurationGateway.queryByComponentName(dto.getComponentName());
        if (null == storageComponentConfigurationEntity){
            throw new BizException(ManagementMsgCode.COMPONENT_NAME_NOT_EXISTS);
        }
        Integer stockQuantity = storageComponentConfigurationEntity.getStockQuantity();
        Integer receivedQuantity = storageComponentConfigurationEntity.getReceivedQuantity();
        if (OperationTypeEnum.OUT.getCode().equals(dto.getOperationType())) {
            if (dto.getOperationNum().compareTo(stockQuantity) > 0) {
                throw new BizException(ManagementMsgCode.NUMBER_ABOVE_STORAGE_QUANTITY);
            }
            StorageRecordEntity storageRecordEntity = ConvertorHelper.copyProperties(dto, StorageRecordEntity.class);
            storageRecordEntity.setOperationTime(LocalDateTime.now());
            storageRecordEntity.setStorageComponentId(storageComponentConfigurationEntity.getId());
            storageRecordGateway.add(storageRecordEntity);
            storageComponentConfigurationEntity.setStockQuantity(stockQuantity - dto.getOperationNum());
            storageComponentConfigurationEntity.setReceivedQuantity(receivedQuantity + dto.getOperationNum());
            storageComponentConfigurationGateway.update(storageComponentConfigurationEntity);
        }else if(OperationTypeEnum.IN.getCode().equals(dto.getOperationType())){
          if (dto.getOperationNum().compareTo(receivedQuantity) > 0){
              throw new BizException(ManagementMsgCode.NUMBER_ABOVE_RECEIVED_QUANTITY);
            }
            StorageRecordEntity storageRecordEntity = ConvertorHelper.copyProperties(dto, StorageRecordEntity.class);
            storageRecordEntity.setOperationTime(LocalDateTime.now());
            storageRecordEntity.setStorageComponentId(storageComponentConfigurationEntity.getId());
            storageRecordGateway.add(storageRecordEntity);
            storageComponentConfigurationEntity.setStockQuantity(stockQuantity + dto.getOperationNum());
            storageComponentConfigurationEntity.setReceivedQuantity(receivedQuantity - dto.getOperationNum());
            storageComponentConfigurationGateway.update(storageComponentConfigurationEntity);
        }
        return 1;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer operateByCode(StorageRecordWithCodeDto dto) {
        StorageRecordEntity storageRecordEntity = ConvertorHelper.copyProperties(dto, StorageRecordEntity.class);
        storageRecordEntity.setOperationTime(LocalDateTime.now());
        List<StorageRecordDetailDTO> detailDTOList = dto.getDetailDTOList();
        log.info("operateByCode detailDTOList  {} ", JSON.toJSONString(detailDTOList));
        if (CollectionUtils.isEmpty(detailDTOList)){
            return 0;
        }
        //因为配件名称唯一,按照配件名称进行分组
        Map<String, List<StorageRecordDetailDTO>> componentNameMap = detailDTOList.stream().collect(Collectors.groupingBy(StorageRecordDetailDTO::getComponentName));
        log.info("operateByCode componentNameMap  {} ", JSON.toJSONString(componentNameMap));
        //根据配件编号查询配件信息，更改配件的库存状态和循环次数
        List<String> componentNoList = detailDTOList.stream().map(StorageRecordDetailDTO::getComponentNo).collect(Collectors.toList());
        List<StorageComponentEntity> storageComponentEntityList = storageComponentGateway.selectByComponentNoList(componentNoList);
        List<String> componentNameList = detailDTOList.stream().map(StorageRecordDetailDTO::getComponentName).collect(Collectors.toList());
        List<StorageComponentConfigurationEntity> storageComponentConfigurationEntityList = storageComponentConfigurationGateway.queryByComponentNameList(componentNameList);
        Map<String, StorageComponentConfigurationEntity> map = storageComponentConfigurationEntityList.stream().collect(Collectors.toMap(StorageComponentConfigurationEntity::getComponentName, v -> v, (v1, v2) -> (v1)));
        log.info("operateByCode map  {} ", JSON.toJSONString(map));
        if (OperationTypeEnum.OUT.getCode().equals(dto.getOperationType())){
           for (StorageComponentEntity entity : storageComponentEntityList) {
               if (StockStateEnum.OUT.getCode().equals(entity.getStockState())){
                   throw new BizException(ManagementMsgCode.COMPONENT_ALREADY_OUT);
               }
               entity.setStockState(StockStateEnum.OUT.getCode());
           }
            for (String componentName : map.keySet()) {
                int frequency = Collections.frequency(componentNameList, componentName);
                log.info("operateByCode operationType {} componentName {} frequency {}",dto.getOperationType(),componentName,frequency);
                StorageComponentConfigurationEntity storageComponentConfigurationEntity = map.get(componentName);
                Integer stockQuantity = storageComponentConfigurationEntity.getStockQuantity();
                Integer receivedQuantity = storageComponentConfigurationEntity.getReceivedQuantity();
                if (Integer.valueOf(frequency).compareTo(stockQuantity) > 0) {
                    throw new BizException(ManagementMsgCode.NUMBER_ABOVE_STORAGE_QUANTITY);
                }
                if (save(storageRecordEntity, componentNameMap, componentName, frequency)) continue;
                storageComponentConfigurationEntity.setStockQuantity(stockQuantity - frequency);
                storageComponentConfigurationEntity.setReceivedQuantity(receivedQuantity + frequency);
                storageComponentConfigurationGateway.update(storageComponentConfigurationEntity);
            }
       }else if (OperationTypeEnum.IN.getCode().equals(dto.getOperationType())) {
            for (String componentName : map.keySet()) {
                int frequency = Collections.frequency(componentNameList, componentName);
                log.info("operateByCode operationType {} componentName {} frequency {}",dto.getOperationType(),componentName,frequency);
                StorageComponentConfigurationEntity configurationEntity = map.get(componentName);
                Integer stockQuantity = configurationEntity.getStockQuantity();
                Integer receivedQuantity = configurationEntity.getReceivedQuantity();
                if (Integer.valueOf(frequency).compareTo(receivedQuantity) > 0) {
                    throw new BizException(ManagementMsgCode.NUMBER_ABOVE_RECEIVED_QUANTITY);
                }
                if (save(storageRecordEntity, componentNameMap, componentName, frequency)) continue;
                configurationEntity.setStockQuantity(stockQuantity + frequency);
                configurationEntity.setReceivedQuantity(receivedQuantity - frequency);
                storageComponentConfigurationGateway.update(configurationEntity);
            }
            for (StorageComponentEntity entity : storageComponentEntityList) {
                if (StockStateEnum.IN.getCode().equals(entity.getStockState())){
                    throw new BizException(ManagementMsgCode.COMPONENT_ALREADY_IN);
                }
                entity.setStockState(StockStateEnum.IN.getCode());
                entity.setCycleTimes(entity.getCycleTimes() + 1);
            }
        }
        storageComponentGateway.batchUpdate(storageComponentEntityList);
        return 1;
    }

    private boolean save(StorageRecordEntity storageRecordEntity, Map<String, List<StorageRecordDetailDTO>> componentNameMap, String componentName, int frequency) {
        List<StorageRecordDetailDTO> storageRecordDetailDTOS = componentNameMap.get(componentName);
        if (CollectionUtils.isEmpty(storageRecordDetailDTOS) || null == storageRecordDetailDTOS.get(0) || null == storageRecordDetailDTOS.get(0).getComponentClassify()) {
            return true;
        }
        StorageComponentConfigurationEntity storageComponentConfigurationEntity = storageComponentConfigurationGateway.queryByComponentName(componentName);
        storageRecordEntity.setStorageComponentId(storageComponentConfigurationEntity.getId());
        storageRecordEntity.setComponentClassify(storageRecordDetailDTOS.get(0).getComponentClassify());
        storageRecordEntity.setOperationNum(frequency);
        Long id = storageRecordGateway.add(storageRecordEntity);

        List<StorageRecordDetailEntity> storageRecordDetailEntityList = ConvertorHelper.convert(storageRecordDetailDTOS, StorageRecordDetailEntity.class);
        for (StorageRecordDetailEntity storageRecordDetailEntity : storageRecordDetailEntityList) {
            storageRecordDetailEntity.setRecordId(id);
        }
        storageRecordDetailGateway.bathSave(storageRecordDetailEntityList);
        return false;
    }

    @Override
    public PageDTO<StorageRecordCO> pageList(StorageRecordQuery query) {
        RecordDomainQuery recordDomainQuery = ConvertorHelper.copyProperties(query, RecordDomainQuery.class);
        PageDTO<StorageRecordEntity> storageRecordEntityPageDTO = storageRecordGateway.pageList(recordDomainQuery);
        PageDTO<StorageRecordCO> pageDTO = ConvertorHelper.convert(storageRecordEntityPageDTO, StorageRecordCO.class);
        return pageDTO;
    }

    @Override
    public PageDTO<StorageRecordDetailCO> detailList(StorageRecordDetailQuery query) {
        RecordDetailDomainQuery recordDetailDomainQuery = ConvertorHelper.copyProperties(query, RecordDetailDomainQuery.class);
        PageDTO<StorageRecordDetailEntity> pageDTO = storageRecordDetailGateway.detailList(recordDetailDomainQuery);
        return ConvertorHelper.convert(pageDTO,StorageRecordDetailCO.class);
    }
}
