package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.StorageComponentDto;
import com.xyy.ebike.management.api.dto.StorageComponentEditDto;
import com.xyy.ebike.management.api.dto.StorageRfidComponentDto;
import com.xyy.ebike.management.api.query.StorageComponentNoQuery;
import com.xyy.ebike.management.api.query.StorageComponentQuery;
import com.xyy.ebike.management.app.StorageComponentService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.enums.ComponentClassifyEnglishEnum;
import com.xyy.ebike.management.common.enums.ComponentClassifyEnum;
import com.xyy.ebike.management.common.enums.HealthStateEnum;
import com.xyy.ebike.management.common.enums.StockStateEnum;
import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.gateway.FileGateway;
import com.xyy.ebike.management.domain.gateway.StorageBatchGateway;
import com.xyy.ebike.management.domain.gateway.StorageComponentConfigurationGateway;
import com.xyy.ebike.management.domain.gateway.StorageComponentGateway;
import com.xyy.exception.BizException;
import com.xyy.ebike.management.api.clientobject.StorageComponentAppCO;
import com.xyy.ebike.management.api.clientobject.StorageComponentCO;
import com.xyy.ebike.management.api.clientobject.StorageImportExcelCO;
import com.xyy.ebike.management.api.clientobject.StorageImportFailureCO;
import org.apache.commons.compress.utils.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @Description 配件信息服务实现
 * @Author 余孛
 * @Date 2022/5/5 10:23
 */
@Service
public class StorageComponentServiceImpl implements StorageComponentService {

    @Autowired
    private StorageComponentGateway storageComponentGateway;

    @Autowired
    private StorageBatchGateway storageBatchGateway;

    @Autowired
    private StorageComponentConfigurationGateway storageComponentConfigurationGateway;




    @Resource
    private FileGateway fileGateway;

    private static final Integer MAX_LENGTH = 20;

    private static final Integer MAX_SIZE = 2000;

    private static final Integer componentClassify = 1;



    private static final String ABOVE_MAX_LENGTH = "编号长度超出20";

    private static final String DB_EXISTS = "系统已存在";

    @Override
    @Transactional(rollbackFor = Exception.class)
    public StorageImportExcelCO addRfid(StorageComponentDto storageComponentDto, Long storageComponentId) {
        storageComponentDto.setComponentClassify(ComponentClassifyEnum.RFID.getCode());
        List<StorageRfidComponentDto> rfidComponentDtoList = storageComponentDto.getRfidComponentDtoList();
        StorageBatchEntity batchEntity = ConvertorHelper.copyProperties(storageComponentDto, StorageBatchEntity.class);
        batchEntity.setStorageComponentId(storageComponentId);
        Long batchId = storageBatchGateway.add(batchEntity);
        StorageComponentConfigurationEntity storageComponentConfigurationEntity = storageComponentConfigurationGateway.queryById(storageComponentId);
        Integer count = 0;
        StorageImportExcelCO storageImportExcelCO = new StorageImportExcelCO();
        List<StorageImportFailureCO> failureList = Lists.newArrayList();
        if (!CollectionUtils.isEmpty(rfidComponentDtoList)) {
            if (rfidComponentDtoList.size() > 1000) {
                throw new BizException(ManagementMsgCode.ABOVE_MAX_SIZE);
            }
            for (StorageRfidComponentDto dto : rfidComponentDtoList) {
                Long fenceNo = dto.getFenceNo();
                String rfidNo = dto.getRfidNo();
                //判断站点ID是否存在
                if(!storageComponentConfigurationGateway.checkFenceId(fenceNo)){
                    StorageImportFailureCO storageImportFailureCO = new StorageImportFailureCO();
                    storageImportFailureCO.setFailureComponentNo("站点ID:"+fenceNo);
                    storageImportFailureCO.setFailureReason(ManagementMsgCode.FENCE_ID_NOT_EXITS.getMsg());
                    failureList.add(storageImportFailureCO);
                    continue;
                }

                List<StorageComponentEntity> entityList = storageComponentGateway.selectByComponentNo(rfidNo);
                if (!CollectionUtils.isEmpty(entityList)) {
                    storageComponentGateway.saveOrUpdateFenceRfid(fenceNo,rfidNo);
                    continue;
                }
                StorageComponentEntity entity = new StorageComponentEntity();
                entity.setComponentNo(rfidNo);
                entity.setBatchId(batchId);
                entity.setBatchNo(storageComponentDto.getBatchNo());
                entity.setStockState(1);
                entity.setCycleTimes(0);
                entity.setWarehousingTime(LocalDateTime.now());
                entity.setConfigId(storageComponentId);
                count += storageComponentGateway.insert(entity);
                //保存或者更新RFID
                storageComponentGateway.saveOrUpdateFenceRfid(fenceNo,rfidNo);
            }
            storageComponentDto.setStorageQuantity(count);
            StorageBatchEntity storageBatchEntity = ConvertorHelper.copyProperties(storageComponentDto, StorageBatchEntity.class);
            storageBatchEntity.setId(batchId);
            storageBatchGateway.update(storageBatchEntity);
            storageComponentConfigurationEntity.setStockQuantity(count + storageComponentConfigurationEntity.getStockQuantity());
            storageComponentConfigurationGateway.update(storageComponentConfigurationEntity);
            storageImportExcelCO.setSuccessCount(rfidComponentDtoList.size() - failureList.size());
            storageImportExcelCO.setFailureCount(failureList.size());
            storageImportExcelCO.setFailureList(failureList);
        } else {
            storageComponentConfigurationEntity.setStockQuantity(storageComponentDto.getStorageQuantity() + storageComponentConfigurationEntity.getStockQuantity());
            storageComponentConfigurationGateway.update(storageComponentConfigurationEntity);
            storageImportExcelCO.setFailureCount(0);
            storageImportExcelCO.setSuccessCount(1);
        }
        return storageImportExcelCO;
    }






    @Override
    @Transactional(rollbackFor = Exception.class)
    public StorageImportExcelCO add(StorageComponentDto storageComponentDto, Long storageComponentId) {
        List<String> componentNoList = storageComponentDto.getComponentNoList();
        storageComponentDto.setComponentClassify(componentClassify);
        StorageBatchEntity batchEntity = ConvertorHelper.copyProperties(storageComponentDto, StorageBatchEntity.class);
        batchEntity.setStorageComponentId(storageComponentId);
        Long batchId = storageBatchGateway.add(batchEntity);
        StorageComponentConfigurationEntity storageComponentConfigurationEntity = storageComponentConfigurationGateway.queryById(storageComponentId);
        Integer count = 0;
        StorageImportExcelCO storageImportExcelCO = new StorageImportExcelCO();
        List<StorageImportFailureCO> failureList = Lists.newArrayList();
        if (!CollectionUtils.isEmpty(componentNoList)) {
            if (componentNoList.size() > MAX_SIZE) {
                throw new BizException(ManagementMsgCode.ABOVE_MAX_SIZE);
            }
            for (String componentNo : componentNoList) {
                if (componentNo.length() > MAX_LENGTH) {
                    StorageImportFailureCO storageImportFailureCO = new StorageImportFailureCO();
                    storageImportFailureCO.setFailureComponentNo(componentNo);
                    storageImportFailureCO.setFailureReason(ABOVE_MAX_LENGTH);
                    failureList.add(storageImportFailureCO);
                    continue;
                }
                List<StorageComponentEntity> entityList = storageComponentGateway.selectByComponentNo(componentNo);
                if (!CollectionUtils.isEmpty(entityList)) {
                    StorageImportFailureCO storageImportFailureCO = new StorageImportFailureCO();
                    storageImportFailureCO.setFailureComponentNo(componentNo);
                    storageImportFailureCO.setFailureReason(DB_EXISTS);
                    failureList.add(storageImportFailureCO);
                    continue;
                }
                StorageComponentEntity entity = new StorageComponentEntity();
                entity.setComponentNo(componentNo);
                entity.setBatchId(batchId);
                entity.setBatchNo(storageComponentDto.getBatchNo());
                entity.setStockState(1);
                entity.setCycleTimes(0);
                entity.setWarehousingTime(LocalDateTime.now());
                entity.setConfigId(storageComponentId);
                count += storageComponentGateway.insert(entity);
            }
            storageComponentDto.setStorageQuantity(count);
            StorageBatchEntity storageBatchEntity = ConvertorHelper.copyProperties(storageComponentDto, StorageBatchEntity.class);
            storageBatchEntity.setId(batchId);
            storageBatchGateway.update(storageBatchEntity);
            storageComponentConfigurationEntity.setStockQuantity(count + storageComponentConfigurationEntity.getStockQuantity());
            storageComponentConfigurationGateway.update(storageComponentConfigurationEntity);
            storageImportExcelCO.setSuccessCount(componentNoList.size() - failureList.size());
            storageImportExcelCO.setFailureCount(failureList.size());
            storageImportExcelCO.setFailureList(failureList);
        } else {
            storageComponentConfigurationEntity.setStockQuantity(storageComponentDto.getStorageQuantity() + storageComponentConfigurationEntity.getStockQuantity());
            storageComponentConfigurationGateway.update(storageComponentConfigurationEntity);
            storageImportExcelCO.setFailureCount(0);
            storageImportExcelCO.setSuccessCount(1);
        }
        return storageImportExcelCO;
    }



    @Override
    public PageDTO<StorageComponentCO> pageList(StorageComponentQuery query) {
        StorageComponentEntity entity = ConvertorHelper.copyProperties(query, StorageComponentEntity.class);
        PageDTO<StorageComponentEntity> storageComponentEntityPageDTO = storageComponentGateway.pageList(query.getPageNum(), query.getPageSize(), entity, query.getWarehousingTimeStart(), query.getWarehousingTimeEnd());
        StorageComponentConfigurationEntity storageComponentConfigurationEntity = storageComponentConfigurationGateway.queryByComponentName(query.getComponentName());
        Integer componentClassify=null;
        if(storageComponentConfigurationEntity!=null && storageComponentConfigurationEntity.getComponentClassify()!=null
        && storageComponentConfigurationEntity.getComponentClassify().equals(ComponentClassifyEnum.RFID.getCode())){
            componentClassify=ComponentClassifyEnum.RFID.getCode();
        }


        PageDTO<StorageComponentCO> pageDTO = ConvertorHelper.convert(storageComponentEntityPageDTO, StorageComponentCO.class);
        if (null != pageDTO && !CollectionUtils.isEmpty(pageDTO.getList())) {
           //获取站点信息
            Map<String, String> rfidFenceMap = null;
            if(ComponentClassifyEnum.RFID.getCode().equals(componentClassify)){
                List<String> rfids = storageComponentEntityPageDTO.getList().stream()
                        .map(StorageComponentEntity::getComponentNo).collect(Collectors.toList());
                 rfidFenceMap = storageComponentGateway.queryFendInfoByRfids(rfids);
            }

            Map<String, String> finalRfidFenceMap = rfidFenceMap;
            Integer finalComponentClassify = componentClassify;
            pageDTO.getList().forEach(storageComponentCO -> {
                if (null != storageComponentConfigurationEntity) {
                    Integer repairMaximum = storageComponentConfigurationEntity.getRepairMaximum();
                    Integer abandonMaximum = storageComponentConfigurationEntity.getAbandonMaximum();
                    Integer cycleTimes = storageComponentCO.getCycleTimes();
                    if (repairMaximum.compareTo(cycleTimes) > 0) {
                        storageComponentCO.setHealthState(HealthStateEnum.NORMAL.getCode());
                    } else if (abandonMaximum.compareTo(cycleTimes) >= 0) {
                        storageComponentCO.setHealthState(HealthStateEnum.REPAIR.getCode());
                    } else {
                        storageComponentCO.setHealthState(HealthStateEnum.ABANDON.getCode());
                    }
                }
                String componentNo = storageComponentCO.getComponentNo();
                storageComponentCO.setFenceInfo(getFenceName(componentNo, finalRfidFenceMap));
                storageComponentCO.setHealthStateName(HealthStateEnum.getMsg(storageComponentCO.getHealthState()));
                storageComponentCO.setStockStateName(StockStateEnum.getMsg(storageComponentCO.getStockState()));
                //先暂时设置为battery，后面根据类型区分
                String en = ComponentClassifyEnglishEnum.BATTERY.getCode();
                if(ComponentClassifyEnum.RFID.getCode().equals(finalComponentClassify)){
                    en = ComponentClassifyEnglishEnum.RFID.getCode();
                }
                storageComponentCO.setComponentClassifyEnglish(en);

            });
        }
        return pageDTO;
    }

    String getFenceName(String rfidCode,Map<String, String> rfidFenceMap){
        if(!CollectionUtils.isEmpty(rfidFenceMap)){
            return rfidFenceMap.get(rfidCode);
        }
        return "";
    }


    @Override
    public StorageComponentAppCO queryByComponentNo(StorageComponentNoQuery query) {
        StorageComponentAppEntity entity = storageComponentGateway.queryByComponentNo(ConvertorHelper.copyProperties(query, StorageComponentNoEntity.class));
        return ConvertorHelper.copyProperties(entity, StorageComponentAppCO.class);
    }

    @Override
    public Integer edit(StorageComponentEditDto storageComponentEditDto) {
        StorageComponentEntity entity = ConvertorHelper.copyProperties(storageComponentEditDto, StorageComponentEntity.class);
        return storageComponentGateway.edit(entity);
    }

}
